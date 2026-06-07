package dao;

import db.DatabaseConnection;
import java.sql.*;

public class ArtisteDAO {

    // 💡 CORRECTION : On supprime la variable globale 'conn' et le constructeur 
    // pour s'aligner sur la nouvelle gestion des connexions.

    // 🔑 1. CONNEXION DE L'ARTISTE (ADMIN)
    public String connecterArtiste(String mail, String motDePasse) {
        // 💡 CORRECTION : On utilise "mdp_artiste" pour correspondre exactement à ta table PostgreSQL
        String sql = "SELECT id_artiste FROM artiste WHERE mail = ? AND mdp_artiste = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, mail);
            pstmt.setString(2, motDePasse); // On injecte le mot de passe reçu du contrôleur
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("id_artiste"); 
                }
            }
        } catch (SQLException e) {
            System.out.println("🚨 Erreur SQL lors de la connexion de l'artiste");
            e.printStackTrace();
        }
        return null; 
    }

    // 📝 INSCRIPTION D'UN NOUVEL ARTISTE
    public boolean inscrireArtiste(String idArtiste, String nom, String prenom, String nomScene, String numeroTel, String mail, String insta, String mdpArtiste) {
        // 💡 La requête SQL intègre maintenant toutes les colonnes de ta capture d'écran
        String sql = "INSERT INTO artiste (id_artiste, nom, prenom, nom_de_scene, numero_tel, mail, insta, mdp_artiste) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, idArtiste);
            pstmt.setString(2, nom);
            pstmt.setString(3, prenom);
            pstmt.setString(4, nomScene);
            pstmt.setString(5, numeroTel); // Récupéré depuis le formulaire
            pstmt.setString(6, mail);
            pstmt.setString(7, insta);     // Récupéré depuis le formulaire
            pstmt.setString(8, mdpArtiste);
            
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("🚨 [SQL Error] Échec de l'inscription de l'artiste !");
            e.printStackTrace();
            return false;
        }
    }

    // 🎵 2. AJOUTER UNE MUSIQUE À LA SET LIST
    public boolean ajouterMusiqueSetList(String id_artiste, String id_musique) {
        String sql = "INSERT INTO set_list (id_artiste, id_musique) VALUES (?, ?)";
        
        // 💡 CORRECTION : On ouvre la connexion directement ici dans le try-with-resources
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, id_artiste);
            pstmt.setString(2, id_musique);
            
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}