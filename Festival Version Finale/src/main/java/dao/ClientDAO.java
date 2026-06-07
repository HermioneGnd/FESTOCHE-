package dao;

import db.DatabaseConnection;
import models.Client;
import java.sql.*;
import java.time.LocalDate;
import java.time.Period;

public class ClientDAO {

    // 💡 CORRECTION : On supprime la variable globale 'conn' et le constructeur 
    // pour éviter les conflits de connexions fermées.

    // 🔑 1. CONNEXION DU CLIENT
    public Client connecterClient(String mail, String motDePasse) {
        String query = "SELECT * FROM clients WHERE mail = ? AND mot_de_passe = ?";
        
        System.out.println("====== [DEBUG] Tentative de connexion ======");
        System.out.println("E-mail reçu : " + mail);
        System.out.println("Mot de passe reçu : " + motDePasse);

        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println("✅ [DEBUG] Connexion à PostgreSQL réussie !");
            
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, mail);
                stmt.setString(2, motDePasse);
                
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        System.out.println("🎉 [DEBUG] Client trouvé dans la base de données !");
                        return new Client(
                            rs.getString("id_client"),
                            rs.getString("nom"),
                            rs.getString("prenom"),
                            rs.getDate("date_naissance"),
                            rs.getString("statut_billet"),
                            rs.getString("numero_tel"),
                            rs.getString("adresse"),
                            rs.getString("mot_de_passe"),
                            rs.getString("mail")
                        );
                    } else {
                        System.out.println("❌ [DEBUG] Aucun client ne correspond à cet e-mail et ce mot de passe.");
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("🚨 [DEBUG] ERREUR CRITIQUE lors de la connexion à la base de données !");
            e.printStackTrace();
        }
        return null;
    }

    // 💾 2. CRÉER UN COMPTE (INSERT)
    public boolean inscrireClient(Client client) {
        String query = "INSERT INTO clients (id_client, nom, prenom, date_naissance, statut_billet, numero_tel, adresse, mot_de_passe, mail) VALUES (?, ?, ?, ?, ?::statut_billet, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, client.getId_client());
            stmt.setString(2, client.getNom());
            stmt.setString(3, client.getPrenom());
            stmt.setDate(4, client.getDate_naissance());
            stmt.setString(5, client.getStatut_billet()); 
            stmt.setString(6, client.getNumero_tel());
            stmt.setString(7, client.getAdresse());
            stmt.setString(8, client.getMot_de_passe());
            stmt.setString(9, client.getMail());

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🎟️ 3. RÉSERVER UN BILLET (TRANSACTION)
    public boolean reserverBillet(String idBillet, Date dateBillet, double prix, String description, String typeBillet, String idClient) {
        String sqlInsertBillet = "INSERT INTO billet (id_billet, date_billet, prix, description_billet, type_billet, id_client) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlUpdateClient = "UPDATE clients SET statut_billet = 'ONE' WHERE id_client = ?";
        
        // 💡 CORRECTION : On ouvre la connexion localement dans le try-with-resources
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false); // Début de la transaction
            
            try (PreparedStatement pstmtB = conn.prepareStatement(sqlInsertBillet);
                 PreparedStatement pstmtC = conn.prepareStatement(sqlUpdateClient)) {
                 
                // Remplissage des données du Billet
                pstmtB.setString(1, idBillet);
                pstmtB.setDate(2, dateBillet);
                pstmtB.setDouble(3, prix);
                pstmtB.setString(4, description);
                pstmtB.setObject(5, typeBillet, Types.OTHER); 
                pstmtB.setString(6, idClient);
                pstmtB.executeUpdate();

                // Mise à jour du statut du Client
                pstmtC.setString(1, idClient);
                pstmtC.executeUpdate();

                conn.commit(); // Validation de la transaction
                return true;
                
            } catch (SQLException e) {
                conn.rollback(); // Annulation en cas d'erreur
                e.printStackTrace();
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        // Plus besoin du bloc finally pour remettre l'autoCommit à true, 
        // la connexion étant détruite/fermée automatiquement à la fin du bloc !
    }
}