package dao;

import db.DatabaseConnection;
import models.Client;
import java.sql.*;
import java.time.LocalDate;
import java.time.Period;

public class ClientDAO {
    private Connection conn;

    public ClientDAO() {
        conn = DatabaseConnection.getConnection();
    }

    // 1. Inscription du client avec vérification de l'âge (> 18 ans)
    public boolean inscrireClient(Client client) {
        // Vérification de l'âge en Java
        LocalDate dateNaissanceLocal = client.getDate_naissance().toLocalDate();
        int age = Period.between(dateNaissanceLocal, LocalDate.now()).getYears();
        
        if (age < 18) {
            System.out.println("Inscription refusée : Le client doit avoir plus de 18 ans.");
            return false;
        }

        // CORRECTION : 'prenom' sans accent pour correspondre à pgAdmin
        String sql = "INSERT INTO client (id_client, nom, prenom, date_naissance, statut_billet, numero_tel, adresse, mot_de_passe, mail) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, client.getId_client());
            pstmt.setString(2, client.getNom());
            pstmt.setString(3, client.getPrenom());
            pstmt.setDate(4, client.getDate_naissance());
            
            // Sécurité pour l'enum personnalisé 'statut_billet'
            pstmt.setObject(5, client.getStatut_billet(), Types.OTHER);
            
            pstmt.setString(6, client.getNumero_tel());
            pstmt.setString(7, client.getAdresse());
            pstmt.setString(8, client.getMot_de_passe());
            pstmt.setString(9, client.getMail());
            
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. Réserver un billet (Ajout du billet lié au client + mise à jour du statut du client)
    // CORRECTION : 'prix' passe en double, ajout de 'description' et liaison de la FK idClient dans le billet
    public boolean reserverBillet(String idBillet, Date dateBillet, double prix, String description, String typeBillet, String idClient) {
        
        String sqlInsertBillet = "INSERT INTO billet (id_billet, date_billet, prix, description_billet, type_billet, id_client) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlUpdateClient = "UPDATE client SET statut_billet = 'ONE' WHERE id_client = ?";
        
        try {
            conn.setAutoCommit(false); // Début de la transaction
            
            try (PreparedStatement pstmtB = conn.prepareStatement(sqlInsertBillet);
                 PreparedStatement pstmtC = conn.prepareStatement(sqlUpdateClient)) {
                 
                // Remplissage des données du Billet
                pstmtB.setString(1, idBillet);
                pstmtB.setDate(2, dateBillet);
                pstmtB.setDouble(3, prix); // Type numeric(10,2) -> setDouble
                pstmtB.setString(4, description);
                // Sécurité pour l'enum type_billet
                pstmtB.setObject(5, typeBillet, Types.OTHER); 
                pstmtB.setString(6, idClient); // Liaison essentielle de la clé étrangère
                pstmtB.executeUpdate();

                // Mise à jour du statut du Client
                pstmtC.setString(1, idClient);
                pstmtC.executeUpdate();

                conn.commit(); // Validation de la transaction si tout est OK
                return true;
                
            } catch (SQLException e) {
                conn.rollback(); // Annulation en cas d'erreur sur l'une des deux requêtes
                e.printStackTrace();
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try { 
                conn.setAutoCommit(true); // Restauration du mode par défaut
            } catch (SQLException ex) { 
                ex.printStackTrace(); 
            }
        }
    }
}