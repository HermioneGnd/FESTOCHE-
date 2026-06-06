package models;

public class SetList {
    private String id_artiste;
    private String id_musique; 

    // --- CONSTRUCTEUR COMPLET ---
    public SetList(String id_artiste, String id_musique) {
        this.id_artiste = id_artiste;
        this.id_musique = id_musique;
    }

    // --- CONSTRUCTEUR VIDE ---
    public SetList() {
    }

    // --- GETTERS ET SETTERS ---
    public String getId_artiste() {
        return id_artiste;
    }

    public void setId_artiste(String id_artiste) {
        this.id_artiste = id_artiste;
    }

    public String getId_musique() {
        return id_musique;
    }

    public void setId_musique(String id_musique) {
        this.id_musique = id_musique;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "SetList{" +
                "id_artiste='" + id_artiste + '\'' +
                ", id_musique='" + id_musique + '\'' +
                '}';
    }
}