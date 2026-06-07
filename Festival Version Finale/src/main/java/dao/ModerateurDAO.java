package dao;

import db.DatabaseConnection;
import java.sql.*;

public class ModerateurDAO {

    // 💡 CORRECTION : Plus de variable 'conn' partagée ni de constructeur bloquant.

    // 1. Planifier un concert
    public boolean planifierConcert(String idArtiste, int idScene, String horaire) {
        String sql = "INSERT INTO concert (id_artiste, id_scene, horaire) VALUES (?, ?, ?)";
        
        // 💡 CORRECTION : Connexion ouverte localement dans le try-with-resources
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, idArtiste);
            pstmt.setInt(2, idScene);
            pstmt.setString(3, horaire); // Gère le character(5) type "20:00"
            
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. Associer un chef op à une scène
    public boolean associerChefOpAScene(String idOp, int idScene) {
        String sql = "UPDATE chef_op SET id_scene = ? WHERE id_op = ?";
        
        // 💡 CORRECTION : Idem ici, une connexion propre et éphémère
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idScene);
            pstmt.setString(2, idOp);
            
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0; 
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}