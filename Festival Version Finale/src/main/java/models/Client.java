package models;
import java.sql.Date;

public class Client {
    private String id_client;
    private String nom;
    private String prenom;
    private Date date_naissance;
    private String statut_billet;
    private String numero_tel;
    private String adresse;
    private String mot_de_passe;
    private String mail;

    // Constructeur
    public Client(String id_client, String nom, String prenom, Date date_naissance, String statut_billet, String numero_tel, String adresse, String mot_de_passe, String mail) {
        this.id_client = id_client;
        this.nom = nom;
        this.prenom = prenom;
        this.date_naissance = date_naissance;
        this.statut_billet = statut_billet;
        this.numero_tel = numero_tel;
        this.adresse = adresse;
        this.mot_de_passe = mot_de_passe;
        this.mail = mail;
    }

    // --- CONSTRUCTEUR VIDE ---
    public Client() {
    }

    // --- GETTERS ET SETTERS ---
    public String getId_client() {
        return id_client;
    }

    public void setId_client(String id_client) {
        this.id_client = id_client;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Date getDate_naissance() {
        return date_naissance;
    }

    public void setDate_naissance(Date date_naissance) {
        this.date_naissance = date_naissance;
    }

    public String getStatut_billet() {
        return statut_billet;
    }

    public void setStatut_billet(String statut_billet) {
        this.statut_billet = statut_billet;
    }

    public String getNumero_tel() {
        return numero_tel;
    }

    public void setNumero_tel(String numero_tel) {
        this.numero_tel = numero_tel;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getMot_de_passe() {
        return mot_de_passe;
    }

    public void setMot_de_passe(String mot_de_passe) {
        this.mot_de_passe = mot_de_passe;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getRole() {
        return "CLIENT"; 
    }   

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "Client{" +
                "id_client='" + id_client + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", date_naissance=" + date_naissance +
                ", statut_billet='" + statut_billet + '\'' +
                ", numero_tel='" + numero_tel + '\'' +
                ", adresse='" + adresse + '\'' +
                ", mail='" + mail + '\'' +
                '}';
    }

}