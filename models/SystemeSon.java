package models;

public class SystemeSon {
    private String id_son;
    private String nom;
    private int puissance; 
    private String marque;

    // --- CONSTRUCTEUR COMPLET ---
    public SystemeSon(String id_son, String nom, int puissance, String marque) {
        this.id_son = id_son;
        this.nom = nom;
        this.puissance = puissance;
        this.marque = marque;
    }

    // --- CONSTRUCTEUR VIDE ---
    public SystemeSon() {
    }

    // --- GETTERS ET SETTERS ---
    public String getId_son() {
        return id_son;
    }

    public void setId_son(String id_son) {
        this.id_son = id_son;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getPuissance() {
        return puissance;
    }

    public void setPuissance(int puissance) {
        this.puissance = puissance;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "SystemeSon{" +
                "id_son='" + id_son + '\'' +
                ", nom='" + nom + '\'' +
                ", puissance=" + puissance + " W" +
                ", marque='" + marque + '\'' +
                '}';
    }
}