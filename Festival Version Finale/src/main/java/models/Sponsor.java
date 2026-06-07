package models;

public class Sponsor {
    private String num_sponsor;
    private String nom;
    private byte[] logo; 

    // --- CONSTRUCTEUR COMPLET ---
    public Sponsor(String num_sponsor, String nom, byte[] logo) {
        this.num_sponsor = num_sponsor;
        this.nom = nom;
        this.logo = logo;
    }

    // --- CONSTRUCTEUR VIDE ---
    public Sponsor() {
    }

    // --- GETTERS ET SETTERS ---
    public String getNum_sponsor() {
        return num_sponsor;
    }

    public void setNum_sponsor(String num_sponsor) {
        this.num_sponsor = num_sponsor;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public byte[] getLogo() {
        return logo;
    }

    public void setLogo(byte[] logo) {
        this.logo = logo;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "Sponsor{" +
                "num_sponsor='" + num_sponsor + '\'' +
                ", nom='" + nom + '\'' +
                ", logo_present=" + (logo != null ? "Oui (" + logo.length + " octets)" : "Non") +
                '}';
    }
}