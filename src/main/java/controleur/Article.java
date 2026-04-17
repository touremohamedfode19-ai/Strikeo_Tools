package controleur;

public class Article {
    private int idarticle ;
    private String designation; 
    private int quantite; 
    private float prix; 
    private String etat; 
    private int idfournisseur; 
    private int idcategorie;

    public Article(int idarticle, String designation, int quantite, float prix, String etat, int idfournisseur, int idcategorie) {
        this.idarticle = idarticle;
        this.designation = designation;
        this.quantite = quantite;
        this.prix = prix;
        this.etat = etat;
        this.idfournisseur = idfournisseur;
        this.idcategorie = idcategorie;
    } 

    public Article(String designation, int quantite, float prix, String etat, int idfournisseur, int idcategorie) {
        this.idarticle = 0;
        this.designation = designation;
        this.quantite = quantite;
        this.prix = prix;
        this.etat = etat;
        this.idfournisseur = idfournisseur;
        this.idcategorie = idcategorie;
    }

    // Getters et Setters
    public int getIdarticle() { return idarticle; }
    public void setIdarticle(int idarticle) { this.idarticle = idarticle; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public float getPrix() { return prix; }
    public void setPrix(float prix) { this.prix = prix; }

    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }

    public int getIdfournisseur() { return idfournisseur; }
    public void setIdfournisseur(int idfournisseur) { this.idfournisseur = idfournisseur; }

    public int getIdcategorie() { return idcategorie; }
    public void setIdcategorie(int idcategorie) { this.idcategorie = idcategorie; } 
}
