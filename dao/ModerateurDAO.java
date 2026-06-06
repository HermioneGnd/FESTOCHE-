package dao;

import db.DatabaseConnection;
import java.sql.*;

public class ModerateurDAO {
    private Connection conn;

    public ModerateurDAO() { 
        conn = DatabaseConnection.getConnection(); 
    }

    // 1. Planifier un concert
    public boolean planifierConcert(String idArtiste, int idScene, String horaire) {
        // CORRECTION : Table 'concert' et colonnes en minuscules pour pgAdmin
        String sql = "INSERT INTO concert (id_artiste, id_scene, horaire) VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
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
    // Modifié : la colonne id_scene étant présente dans ton pgAdmin, on applique un UPDATE direct
    public boolean associerChefOpAScene(String idOp, int idScene) {
        String sql = "UPDATE chef_op SET id_scene = ? WHERE id_op = ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idScene);
            pstmt.setString(2, idOp);
            
            int rowsUpdated = pstmt.executeUpdate();
            // Renvoie true si le chef op existait et a bien été mis à jour
            return rowsUpdated > 0; 
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}