package controleur;

public class Fournisseur {
    private int idFournisseur;
    private String nom;
    private String adresse;
    private String email;
    private String mdp;
    private String tel;

    // Constructeur sans ID (pour création avant insertion en BDD)
    public Fournisseur(String nom, String adresse, String email, String mdp, String tel) {
        this.nom = nom;
        this.adresse = adresse;
        this.email = email;
        this.mdp = mdp;
        this.tel = tel;
    }

    // Constructeur avec ID (pour récupération depuis la BDD)
    public Fournisseur(int idFournisseur, String nom, String adresse, String email, String mdp, String tel) {
        this.idFournisseur = idFournisseur;
        this.nom = nom;
        this.adresse = adresse;
        this.email = email;
        this.mdp = mdp;
        this.tel = tel;
    }

    // Getters et Setters
    public int getIdFournisseur() {
        return idFournisseur;
    }

    public void setIdFournisseur(int idFournisseur) {
        this.idFournisseur = idFournisseur;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMdp() {
        return mdp;
    }

    public void setMdp(String mdp) {
        this.mdp = mdp;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

 
}