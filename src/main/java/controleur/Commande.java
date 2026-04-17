package controleur;

public class Commande {
	private int idcommande;
	private String datecommande;
	private float prixtotal;
	private String adresselivraison;
	private int idadmin;
	private int idcategorie;
	private String codeproduit;
	private String designationproduit;

	public Commande(int idcommande, String datecommande, float prixtotal, String adresselivraison, int idadmin) {
		this(idcommande, datecommande, prixtotal, adresselivraison, idadmin, 0, "", "");
	}

	public Commande(int idcommande, String datecommande, float prixtotal, String adresselivraison, int idadmin,
			int idcategorie, String codeproduit, String designationproduit) {
		this.idcommande = idcommande;
		this.datecommande = datecommande;
		this.prixtotal = prixtotal;
		this.adresselivraison = adresselivraison;
		this.idadmin = idadmin;
		this.idcategorie = idcategorie;
		this.codeproduit = (codeproduit == null) ? "" : codeproduit;
		this.designationproduit = (designationproduit == null) ? "" : designationproduit;
	}

	public Commande(String datecommande, float prixtotal, String adresselivraison, int idadmin) {
		this(0, datecommande, prixtotal, adresselivraison, idadmin, 0, "", "");
	}

	public int getIdcommande() {
		return idcommande;
	}

	public String getDatecommande() {
		return datecommande;
	}

	public float getPrixtotal() {
		return prixtotal;
	}

	public String getAdresselivraison() {
		return adresselivraison;
	}

	public int getIdadmin() {
		return idadmin;
	}

	public int getIdcategorie() {
		return idcategorie;
	}

	public String getCodeproduit() {
		return codeproduit;
	}

	public String getDesignationproduit() {
		return designationproduit;
	}
}
