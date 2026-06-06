package models;

public class Concert {
    private String id_artiste;
    private int id_scene; 
    private String horaire; 

    // --- CONSTRUCTEUR COMPLET ---
    public Concert(String id_artiste, int id_scene, String horaire) {
        this.id_artiste = id_artiste;
        this.id_scene = id_scene;
        this.horaire = horaire;
    }

    // --- CONSTRUCTEUR VIDE ---
    public Concert() {
    }

    // --- GETTERS ET SETTERS ---
    public String getId_artiste() {
        return id_artiste;
    }

    public void setId_artiste(String id_artiste) {
        this.id_artiste = id_artiste;
    }

    public int getId_scene() {
        return id_scene;
    }

    public void setId_scene(int id_scene) {
        this.id_scene = id_scene;
    }

    public String getHoraire() {
        return horaire;
    }

    public void setHoraire(String horaire) {
        this.horaire = horaire;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "Concert{" +
                "id_artiste='" + id_artiste + '\'' +
                ", id_scene=" + id_scene +
                ", horaire='" + horaire + '\'' +
                '}';
    }
}