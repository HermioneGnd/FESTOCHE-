package models;

import java.sql.Date;

public class Billet {
    private String id_billet;
    private Date date_billet;
    private double prix; 
    private String description_billet;
    private String type_billet; 
    private String id_client; 

    // --- CONSTRUCTEUR COMPLET ---
    public Billet(String id_billet, Date date_billet, double prix, String description_billet, 
                  String type_billet, String id_client) {
        this.id_billet = id_billet;
        this.date_billet = date_billet;
        this.prix = prix;
        this.description_billet = description_billet;
        this.type_billet = type_billet;
        this.id_client = id_client;
    }

    // --- CONSTRUCTEUR VIDE ---
    public Billet() {
    }

    // --- GETTERS ET SETTERS ---
    public String getId_billet() {
        return id_billet;
    }

    public void setId_billet(String id_billet) {
        this.id_billet = id_billet;
    }

    public Date getDate_billet() {
        return date_billet;
    }

    public void setDate_billet(Date date_billet) {
        this.date_billet = date_billet;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public String getDescription_billet() {
        return description_billet;
    }

    public void setDescription_billet(String description_billet) {
        this.description_billet = description_billet;
    }

    public String getType_billet() {
        return type_billet;
    }

    public void setType_billet(String type_billet) {
        this.type_billet = type_billet;
    }

    public String getId_client() {
        return id_client;
    }

    public void setId_client(String id_client) {
        this.id_client = id_client;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "Billet{" +
                "id_billet='" + id_billet + '\'' +
                ", date_billet=" + date_billet +
                ", prix=" + prix + " €" +
                ", description_billet='" + description_billet + '\'' +
                ", type_billet='" + type_billet + '\'' +
                ", id_client='" + id_client + '\'' +
                '}';
    }
}