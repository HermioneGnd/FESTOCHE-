package models;

public class Artiste {
    private String id_artiste;
    private String nom_de_scene;
    private String nom;
    private String prenom;
    private String numero_tel;
    private String mail;
    private String insta;
    private String mdp_artiste;

    // --- CONSTRUCTEUR COMPLET ---
    public Artiste(String id_artiste, String nom_de_scene, String nom, String prenom, 
                   String numero_tel, String mail, String insta, String mdp_artiste) {
        this.id_artiste = id_artiste;
        this.nom_de_scene = nom_de_scene;
        this.nom = nom;
        this.prenom = prenom;
        this.numero_tel = numero_tel;
        this.mail = mail;
        this.insta = insta;
        this.mdp_artiste = mdp_artiste;
    }

    // --- CONSTRUCTEUR VIDE  ---
    public Artiste() {
    }

    // --- GETTERS ET SETTERS ---
    public String getId_artiste() {
        return id_artiste;
    }

    public void setId_artiste(String id_artiste) {
        this.id_artiste = id_artiste;
    }

    public String getNom_de_scene() {
        return nom_de_scene;
    }

    public void setNom_de_scene(String nom_de_scene) {
        this.nom_de_scene = nom_de_scene;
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

    public String getNumero_tel() {
        return numero_tel;
    }

    public void setNumero_tel(String numero_tel) {
        this.numero_tel = numero_tel;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getInsta() {
        return insta;
    }

    public void setInsta(String insta) {
        this.insta = insta;
    }

    public String getMdp_artiste() {
        return mdp_artiste;
    }

    public void setMdp_artiste(String mdp_artiste) {
        this.mdp_artiste = mdp_artiste;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "Artiste{" +
                "id_artiste='" + id_artiste + '\'' +
                ", nom_de_scene='" + nom_de_scene + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", numero_tel='" + numero_tel + '\'' +
                ", mail='" + mail + '\'' +
                ", insta='" + insta + '\'' +
                '}';
    }
}