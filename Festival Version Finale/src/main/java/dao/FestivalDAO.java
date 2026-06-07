package dao;

import db.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FestivalDAO {

    // 💡 CORRECTION : On a supprimé la variable 'conn' globale et le constructeur 
    // qui faisait planter la compilation Maven.

    // 1. Obtenir la programmation complète (Artiste, jour, heure, scène)
    public void afficherProgrammation() {
        String sql = "SELECT a.nom_de_scene, c.horaire, s.nom as nom_scene " +
                     "FROM concert c " +
                     "JOIN artiste a ON c.id_artiste = a.id_artiste " +
                     "JOIN scene s ON c.id_scene = s.id_scene " +
                     "ORDER BY c.horaire ASC";
                     
        // 💡 CORRECTION : On ouvre la connexion directement dans le try-with-resources
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
             
            while (rs.next()) {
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
        String sql = "SELECT * FROM artiste WHERE nom_de_scene = ?";
        
        // 💡 CORRECTION : La connexion s'ouvre proprement ici aussi
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nomSceneRecherche);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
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

    // 3. Récupérer la programmation pour l'affichage Web (Thymeleaf)
    public List<models.Concert> getProgrammationWeb() {
        List<models.Concert> liste = new ArrayList<>();
        String sql = "SELECT a.nom_de_scene, c.horaire, s.nom as nom_scene, c.id_artiste, c.id_scene " +
                    "FROM concert c JOIN artiste a ON c.id_artiste = a.id_artiste " +
                    "JOIN scene s ON c.id_scene = s.id_scene ORDER BY c.horaire ASC";
        
        try (Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement(); 
            ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                // 💡 ICI : On change rs.getString("id_artiste") par rs.getString("nom_de_scene")
                models.Concert c = new models.Concert(
                    rs.getString("nom_de_scene"), // 👈 C'est ce paramètre qui change tout !
                    rs.getInt("id_scene"), 
                    rs.getString("horaire")
                );
                liste.add(c);
            }
        } catch (SQLException e) { 
            e.printStackTrace(); 
        }
        return liste;
    }

    // 4. Ajouter un nouveau concert
    public boolean ajouterConcert(String nomScene, int idScene, String horaire) {
        String sql = "INSERT INTO concert (id_artiste, id_scene, horaire) " +
                    "VALUES ((SELECT id_artiste FROM artiste WHERE nom_de_scene = ? LIMIT 1), ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nomScene);
            pstmt.setInt(2, idScene);
            pstmt.setString(3, horaire);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 5. Supprimer un concert existant
    public boolean supprimerConcert(String nomScene, int idScene, String horaire) {
        String sql = "DELETE FROM concert WHERE id_artiste = (SELECT id_artiste FROM artiste WHERE nom_de_scene = ? LIMIT 1) " +
                    "AND id_scene = ? AND horaire = ?";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nomScene);
            pstmt.setInt(2, idScene);
            pstmt.setString(3, horaire);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 6. Ajouter une musique à la setlist de l'artiste
    public boolean ajouterMusiqueSetlist(String nomScene, String titre) {
        // 💡 On part du principe que tu as une table 'setlist' ou 'musique' avec 'id_artiste' et 'titre'
        String sql = "INSERT INTO setlist (id_artiste, titre) " +
                    "VALUES ((SELECT id_artiste FROM artiste WHERE nom_de_scene = ? LIMIT 1), ?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nomScene);
            pstmt.setString(2, titre);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 7. Récupérer la liste des billets disponibles
    public List<models.Billet> getBillets() {
        List<models.Billet> liste = new ArrayList<>();
        String sql = "SELECT id_billet, type_billet, prix FROM billet";
        
        try (Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                // 1. On instancie un objet Billet grâce au constructeur vide 🟢
                models.Billet b = new models.Billet();
                
                // 2. On remplit uniquement les attributs dont on a besoin avec les setters
                b.setId_billet(rs.getString("id_billet")); // C'est bien un String ici !
                b.setType_billet(rs.getString("type_billet"));
                b.setPrix(rs.getDouble("prix"));
                
                // 3. On l'ajoute à la liste
                liste.add(b);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    // 8. Acheter un billet et modifier le 'statut_billet' du client
    public boolean acheterBillet(String mailClient, String typeBillet) {
        // On met à jour la colonne statut_billet de l'utilisateur avec le type de pass choisi
        String sql = "UPDATE utilisateur SET statut_billet = ? WHERE mail = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "Acheté (" + typeBillet + ")");
            pstmt.setString(2, mailClient);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}