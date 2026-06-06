package models;

public class ItemMerch {
    private String id_item;
    private String nom;
    private double prix; 
    private byte[] image_item; 
    private String categorie;
    private String en_stock;
    private String taille;

    // --- CONSTRUCTEUR COMPLET ---
    public ItemMerch(String id_item, String nom, double prix, byte[] image_item, 
                     String categorie, String en_stock, String taille) {
        this.id_item = id_item;
        this.nom = nom;
        this.prix = prix;
        this.image_item = image_item;
        this.categorie = categorie;
        this.en_stock = en_stock;
        this.taille = taille;
    }

    // --- CONSTRUCTEUR VIDE ---
    public ItemMerch() {
    }

    // --- GETTERS ET SETTERS ---
    public String getId_item() {
        return id_item;
    }

    public void setId_item(String id_item) {
        this.id_item = id_item;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public byte[] getImage_item() {
        return image_item;
    }

    public void setImage_item(byte[] image_item) {
        this.image_item = image_item;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getEn_stock() {
        return en_stock;
    }

    public void setEn_stock(String en_stock) {
        this.en_stock = en_stock;
    }

    public String getTaille() {
        return taille;
    }

    public void setTaille(String taille) {
        this.taille = taille;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "ItemMerch{" +
                "id_item='" + id_item + '\'' +
                ", nom='" + nom + '\'' +
                ", prix=" + prix + " €" +
                ", categorie='" + categorie + '\'' +
                ", en_stock='" + en_stock + '\'' +
                ", taille='" + taille + '\'' +
                ", image_presente=" + (image_item != null ? "Oui (" + image_item.length + " octets)" : "Non") +
                '}';
    }
}