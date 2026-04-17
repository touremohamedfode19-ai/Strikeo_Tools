package controleur;

public class Categorie {
	private int idcategorie;
	private String libelle;

	public Categorie(int idcategorie, String libelle) {
		this.idcategorie = idcategorie;
		this.libelle = libelle;
	}

	public int getIdcategorie() {
		return idcategorie;
	}

	public String getLibelle() {
		return libelle;
	}
}
