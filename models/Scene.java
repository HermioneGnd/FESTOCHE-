package models;

public class Scene {
    private int id_scene; 
    private String nom;
    private String emplacement;
    private int capacite_max; 
    private String id_son; 
    private String num_sponsor; 

    // --- CONSTRUCTEUR COMPLET ---
    public Scene(int id_scene, String nom, String emplacement, int capacite_max, 
                 String id_son, String num_sponsor) {
        this.id_scene = id_scene;
        this.nom = nom;
        this.emplacement = emplacement;
        this.capacite_max = capacite_max;
        this.id_son = id_son;
        this.num_sponsor = num_sponsor;
    }

    // --- CONSTRUCTEUR VIDE ---
    public Scene() {
    }

    // --- GETTERS ET SETTERS ---
    public int getId_scene() {
        return id_scene;
    }

    public void setId_scene(int id_scene) {
        this.id_scene = id_scene;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmplacement() {
        return emplacement;
    }

    public void setEmplacement(String emplacement) {
        this.emplacement = emplacement;
    }

    public int getCapacite_max() {
        return capacite_max;
    }

    public void setCapacite_max(int capacite_max) {
        this.capacite_max = capacite_max;
    }

    public String getId_son() {
        return id_son;
    }

    public void setId_son(String id_son) {
        this.id_son = id_son;
    }

    public String getNum_sponsor() {
        return num_sponsor;
    }

    public void setNum_sponsor(String num_sponsor) {
        this.num_sponsor = num_sponsor;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "Scene{" +
                "id_scene=" + id_scene +
                ", nom='" + nom + '\'' +
                ", emplacement='" + emplacement + '\'' +
                ", capacite_max=" + capacite_max +
                ", id_son='" + id_son + '\'' +
                ", num_sponsor='" + num_sponsor + '\'' +
                '}';
    }
}