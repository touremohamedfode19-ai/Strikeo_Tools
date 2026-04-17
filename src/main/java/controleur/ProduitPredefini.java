package controleur;

/**
 * Représente un produit "template" utilisé pour préremplir et attribuer
 * automatiquement des articles à un fournisseur selon son nom.
 */
public class ProduitPredefini {
	// Identifiant métier (ex: PC001) utilisé dans les menus de sélection.
	private String code;
	private String designation;
	private int quantite;
	private float prix;
	private String etat;
	private int idcategorie;
	private String fournisseurNom;

	public ProduitPredefini(String code, String designation, int quantite, float prix, String etat, int idcategorie,
			String fournisseurNom) {
		this.code = code;
		this.designation = designation;
		this.quantite = quantite;
		this.prix = prix;
		this.etat = etat;
		this.idcategorie = idcategorie;
		this.fournisseurNom = fournisseurNom;
	}

	public String getCode() {
		return code;
	}

	public String getDesignation() {
		return designation;
	}

	public int getQuantite() {
		return quantite;
	}

	public float getPrix() {
		return prix;
	}

	public String getEtat() {
		return etat;
	}

	public int getIdcategorie() {
		return idcategorie;
	}

	public String getFournisseurNom() {
		return fournisseurNom;
	}
}
