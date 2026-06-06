import db.DatabaseConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        // 1. On récupère la connexion
        Connection conn = DatabaseConnection.getConnection();
        
        if (conn != null) {
            System.out.println("✅ Le pont est solide ! Passons au test de données...");
            
            // 2. On prépare notre requête SQL (Attention aux majuscules/minuscules selon ton script pgAdmin)
            String sql = "SELECT * FROM artiste"; 
            
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                 
                System.out.println("\n🚀 --- DONNÉES RÉCUPÉRÉES DE PGADMIN ---");
                boolean aDesDonnees = false;
                
                // 3. On parcourt les résultats renvoyés par PostgreSQL
                while (rs.next()) {
                    aDesDonnees = true;
                    // Remplace "nom_de_scène" par le nom exact de ta colonne si besoin
                    String nomScene = rs.getString("nom_de_scene");
                    String instagram = rs.getString("insta");
                    
                    System.out.println("🎵 Artiste en BDD : " + nomScene + " (Insta : " + instagram + ")");
                }
                
                if (!aDesDonnees) {
                    System.out.println("La connexion fonctionne parfaitement, mais ta table 'Artiste' est vide.");
                }
                
            } catch (Exception e) {
                System.out.println("❌ Erreur lors de la lecture des tables : " + e.getMessage());
                System.out.println("Astuce : Vérifie que la table 'Artiste' et ses colonnes existent sous ce nom exact dans pgAdmin.");
            }
        }
    }
}