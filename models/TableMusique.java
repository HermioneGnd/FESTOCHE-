package models;

import java.sql.Time;

public class TableMusique {
    private String id_musique;
    private String titre;
    private String auteur;
    private Time duree; 
    private String label_musique; 

    // --- CONSTRUCTEUR COMPLET ---
    public TableMusique(String id_musique, String titre, String auteur, Time duree, String label_musique) {
        this.id_musique = id_musique;
        this.titre = titre;
        this.auteur = auteur;
        this.duree = duree;
        this.label_musique = label_musique;
    }

    // --- CONSTRUCTEUR VIDE ---
    public TableMusique() {
    }

    // --- GETTERS ET SETTERS ---
    public String getId_musique() {
        return id_musique;
    }

    public void setId_musique(String id_musique) {
        this.id_musique = id_musique;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public Time getDuree() {
        return duree;
    }

    public void setDuree(Time duree) {
        this.duree = duree;
    }

    public String getLabel_musique() {
        return label_musique;
    }

    public void setLabel_musique(String label_musique) {
        this.label_musique = label_musique;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "TableMusique{" +
                "id_musique='" + id_musique + '\'' +
                ", titre='" + titre + '\'' +
                ", auteur='" + auteur + '\'' +
                ", duree=" + duree +
                ", label_musique='" + label_musique + '\'' +
                '}';
    }
}