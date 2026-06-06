package models;

public class ChefOp {
    private String id_op;
    private String numero_tel;
    private String nom;
    private String prenom;
    private String mail;
    private int id_scene; 

    // --- CONSTRUCTEUR COMPLET ---
    public ChefOp(String id_op, String numero_tel, String nom, String prenom, String mail, int id_scene) {
        this.id_op = id_op;
        this.numero_tel = numero_tel;
        this.nom = nom;
        this.prenom = prenom;
        this.mail = mail;
        this.id_scene = id_scene;
    }

    // --- CONSTRUCTEUR VIDE ---
    public ChefOp() {
    }

    // --- GETTERS ET SETTERS ---
    public String getId_op() {
        return id_op;
    }

    public void setId_op(String id_op) {
        this.id_op = id_op;
    }

    public String getNumero_tel() {
        return numero_tel;
    }

    public void setNumero_tel(String numero_tel) {
        this.numero_tel = numero_tel;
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

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public int getId_scene() {
        return id_scene;
    }

    public void setId_scene(int id_scene) {
        this.id_scene = id_scene;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "ChefOp{" +
                "id_op='" + id_op + '\'' +
                ", numero_tel='" + numero_tel + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", mail='" + mail + '\'' +
                ", id_scene=" + id_scene +
                '}';
    }
}