package dao;

import db.DatabaseConnection;
import java.sql.*;

public class FestivalDAO {
    private Connection conn;

    public FestivalDAO() { 
        conn = DatabaseConnection.getConnection(); 
    }

    // 1. Obtenir la programmation complète (Artiste, jour, heure, scène)
    public void afficherProgrammation() {
        // CORRECTION : Tout en minuscules et sans accent sur 'nom_de_scene' et 'scene'
        String sql = "SELECT a.nom_de_scene, c.horaire, s.nom as nom_scene " +
                     "FROM concert c " +
                     "JOIN artiste a ON c.id_artiste = a.id_artiste " +
                     "JOIN scene s ON c.id_scene = s.id_scene " +
                     "ORDER BY c.horaire ASC";
                     
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
             
            while (rs.next()) {
                // CORRECTION : Les labels du rs.getString() doivent être en minuscules
                System.out.println("Artiste: " + rs.getString("nom_de_scene") + 
                                   " | Heure: " + rs.getString("horaire") + 
                                   " | Scène: " + rs.getString("nom_scene"));
            }
        } catch (SQLException e) { 
            e.printStackTrace(); 
        }
    }

    // 2. Rechercher un artiste spécifique par son nom de scène
    public void rechercherArtiste(String nomSceneRecherche) {
        // CORRECTION : Table et colonne en minuscules et sans accent
        String sql = "SELECT * FROM artiste WHERE nom_de_scene = ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nomSceneRecherche);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    // CORRECTION : Respect strict du nom des colonnes (nom, prenom, insta)
                    System.out.println("Artiste trouvé : " + rs.getString("nom_de_scene") + 
                                       " (" + rs.getString("prenom") + " " + rs.getString("nom") + ")");
                    System.out.println("Insta: " + rs.getString("insta"));
                } else {
                    System.out.println("Artiste non trouvé.");
                }
            }
        } catch (SQLException e) { 
            e.printStackTrace(); 
        }
    }
}