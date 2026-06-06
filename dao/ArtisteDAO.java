package dao;

import db.DatabaseConnection;
import java.sql.*;

public class ArtisteDAO {
    private Connection conn;

    public ArtisteDAO() { 
        conn = DatabaseConnection.getConnection(); 
    }

    // 1. Ajouter une musique à la Set List d'un artiste
    // CORRECTION : On passe désormais les identifiants (idArtiste, idMusique) car la table set_list stocke des clés étrangères
    public boolean ajouterMusiqueSetList(String idArtiste, String idMusique) {
        // CORRECTION : Table et colonnes en minuscules + utilisation des vrais noms de colonnes (id_artiste, id_musique)
        String sql = "INSERT INTO set_list (id_artiste, id_musique) VALUES (?, ?)";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idArtiste);
            pstmt.setString(2, idMusique);
            
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}