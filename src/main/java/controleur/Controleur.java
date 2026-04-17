package controleur;

import java.util.ArrayList;

import modele.Modele;

public class Controleur {
	// Catalogue de référence utilisé pour proposer/attribuer des produits
	// automatiquement quand un fournisseur est créé.
	private static final ArrayList<ProduitPredefini> PRODUITS_PREDEFINIS = new ArrayList<ProduitPredefini>();

	static {
		PRODUITS_PREDEFINIS.add(
				new ProduitPredefini("PC001", "Tour RTX 4070 — Ryzen 7", 12, 1899f, "Neuf", 1, "GameTech Pro"));
		PRODUITS_PREDEFINIS.add(
				new ProduitPredefini("PC002", "PC portable 17\" — RTX 4060", 8, 1249f, "Neuf", 1, "GameTech Pro"));
		PRODUITS_PREDEFINIS
				.add(new ProduitPredefini("PC003", "Mini-PC gaming", 6, 899f, "Neuf", 1, "GameTech Pro"));
		PRODUITS_PREDEFINIS.add(
				new ProduitPredefini("PC004", "Station e-sport complète", 4, 2450f, "Neuf", 1, "GameTech Pro"));

		PRODUITS_PREDEFINIS.add(
				new ProduitPredefini("CNS001", "Console nouvelle génération", 8, 549f, "Neuf", 2, "ConsoleWorld"));
		PRODUITS_PREDEFINIS
				.add(new ProduitPredefini("CNS002", "Pack famille + jeu", 5, 629f, "Neuf", 2, "ConsoleWorld"));
		PRODUITS_PREDEFINIS
				.add(new ProduitPredefini("CNS003", "Console portable OLED", 7, 419f, "Neuf", 2, "ConsoleWorld"));

		PRODUITS_PREDEFINIS
				.add(new ProduitPredefini("MNT001", "Manette sans fil pro", 20, 69f, "Neuf", 3, "ControlX"));
		PRODUITS_PREDEFINIS
				.add(new ProduitPredefini("MNT002", "Manette compétition", 14, 89f, "Neuf", 3, "ControlX"));
		PRODUITS_PREDEFINIS.add(new ProduitPredefini("MNT003", "Kit 2 manettes", 10, 119f, "Neuf", 3, "ControlX"));
		PRODUITS_PREDEFINIS.add(new ProduitPredefini("MNT004", "Volant + pédales", 5, 199f, "Neuf", 3, "ControlX"));

		PRODUITS_PREDEFINIS
				.add(new ProduitPredefini("ACC001", "Casque 7.1 surround", 15, 129f, "Neuf", 4, "GearPulse"));
		PRODUITS_PREDEFINIS
				.add(new ProduitPredefini("ACC002", "Clavier mécanique RGB", 15, 99f, "Neuf", 4, "GearPulse"));
		PRODUITS_PREDEFINIS
				.add(new ProduitPredefini("ACC003", "Souris 25k DPI", 18, 79f, "Neuf", 4, "GearPulse"));
		PRODUITS_PREDEFINIS.add(new ProduitPredefini("ACC004", "Tapis XXL", 20, 39f, "Neuf", 4, "GearPulse"));
	}

	private static String normaliserNom(String nom) {
		if (nom == null) {
			return "";
		}
		// Normalisation pour comparer les noms sans effet de casse/espaces.
		return nom.trim().toLowerCase();
	}

	private static int idCategorieDepuisSlug(String categorie) {
		if (categorie == null) {
			return 1;
		}
		String slug = categorie.trim().toLowerCase();
		switch (slug) {
		case "pc_gamer":
			return 1;
		case "consoles":
			return 2;
		case "manettes":
			return 3;
		case "accessoires":
			return 4;
		default:
			return 1;
		}
	}

	private static ProduitPredefini produitParCode(String codeProduit) {
		if (codeProduit == null) {
			return null;
		}
		for (ProduitPredefini produit : PRODUITS_PREDEFINIS) {
			if (produit.getCode().equalsIgnoreCase(codeProduit.trim())) {
				return produit;
			}
		}
		return null;
	}

	public static void insertArticle (Article unArt) {
		//controle des données avant insertion 
		
		Modele.insertArticle(unArt);
	}
	
	public static ArrayList<Article> selectArticles(){
		return Modele.selectArticle(); 
	}

	public static ArrayList<Categorie> selectCategories() {
		return Modele.selectCategories();
	}

	public static int totalQuantiteParCategorie(int idCategorie) {
		return Modele.totalQuantiteParCategorie(idCategorie);
	}

	public static int stockDisponibleParCategorie(int idCategorie) {
		return Modele.stockDisponibleParCategorie(idCategorie);
	}

	public static int stockDisponibleParProduit(int idCategorie, String codeProduit) {
		return Modele.stockDisponibleParProduit(idCategorie, codeProduit);
	}

	public static boolean commanderDepuisCatalogue(String categorie, String codeProduit, int idAdmin) {
		int idCategorie = idCategorieDepuisSlug(categorie);
		ProduitPredefini produit = produitParCode(codeProduit);
		if (produit == null || produit.getIdcategorie() != idCategorie) {
			return false;
		}
		return Modele.commanderProduitEtCreerCommande(idCategorie, produit.getCode(), produit.getDesignation(),
				produit.getPrix(), idAdmin);
	}

	public static void insertCommande(Commande uneCommande) {
		Modele.insertCommande(uneCommande);
	}

	public static ArrayList<Commande> selectCommandes() {
		return Modele.selectCommandes();
	}

	public static void deleteCommande(int idCommande) {
		Modele.deleteCommande(idCommande);
	}

	public static void deleteArticle(int idArticle) {
		Modele.deleteArticle(idArticle);
	}
	
	public static ArrayList<Fournisseur> selectFournisseurs(){
		return Modele.selectFournisseurs(); 
	}
	
	public static int insertFournisseur(Fournisseur unFournisseur) {
		return Modele.insertFournisseur(unFournisseur);
	}
	
	public static void deleteFournisseur(int idFournisseur) {
		Modele.deleteFournisseur(idFournisseur);
	}
	
	public static Fournisseur connexionFournisseur(String email, String mdp) {
		return Modele.connexionFournisseur(email, mdp);
	}

	public static String connexionAdmin(String identifiant, String mdp) {
		return Modele.connexionAdmin(identifiant, mdp);
	}

	public static ArrayList<ProduitPredefini> getProduitsPredefinis() {
		// Retourne une copie pour éviter la modification directe du catalogue.
		return new ArrayList<ProduitPredefini>(PRODUITS_PREDEFINIS);
	}

	public static ArrayList<ProduitPredefini> getProduitsPredefinisParNomFournisseur(String nomFournisseur) {
		ArrayList<ProduitPredefini> resultats = new ArrayList<ProduitPredefini>();
		String nomRef = normaliserNom(nomFournisseur);
		for (ProduitPredefini produit : PRODUITS_PREDEFINIS) {
			if (normaliserNom(produit.getFournisseurNom()).equals(nomRef)) {
				resultats.add(produit);
			}
		}
		return resultats;
	}

	public static void attribuerProduitsPredefinisAuFournisseur(int idFournisseur, String nomFournisseur, String[] codesProduits) {
		ArrayList<ProduitPredefini> produitsCibles = new ArrayList<ProduitPredefini>();

		if (codesProduits == null || codesProduits.length == 0) {
			// Si rien n'est sélectionné, on attribue tous les produits correspondant
			// au nom fournisseur prédéfini.
			produitsCibles = getProduitsPredefinisParNomFournisseur(nomFournisseur);
		} else {
			// Sinon, on ne prend que les produits explicitement sélectionnés.
			for (String code : codesProduits) {
				for (ProduitPredefini produit : PRODUITS_PREDEFINIS) {
					if (produit.getCode().equals(code)
							&& normaliserNom(produit.getFournisseurNom()).equals(normaliserNom(nomFournisseur))) {
						produitsCibles.add(produit);
					}
				}
			}
		}

		if (!produitsCibles.isEmpty()) {
			// Délégation au modèle pour l'insertion ou la mise à jour en base.
			Modele.attribuerProduitsPredefinis(idFournisseur, produitsCibles);
		}
	}
	
}
