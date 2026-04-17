package modele;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import controleur.Article;
import controleur.Categorie;
import controleur.Commande;
import controleur.Fournisseur;
import controleur.ProduitPredefini;
 
public class Modele {
	// Point d'accès unique à la base pour toutes les opérations du modèle.
	private static BDD uneBdd = new BDD("localhost:3306", "strikeo_tools", "root", ""); 
	private static final int STOCK_INITIAL_PAR_CATEGORIE = 50;

	private static String echapper(String valeur) {
		if (valeur == null) {
			return "";
		}
		// Protection minimale contre les quotes dans les chaînes SQL.
		return valeur.replace("'", "''");
	}

	private static void initialiserCategoriesParDefaut() {
		String req = "insert into categorie (idcategorie, libelle) values "
				+ "(1, 'PC Gamer'), (2, 'Consoles'), (3, 'Manettes'), (4, 'Accessoires') "
				+ "on duplicate key update libelle = values(libelle) ;";
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			unStat.execute(req);
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible d'executer la requete : " + req);
			exp.printStackTrace();
		}
	}

	private static void initialiserStockParDefaut() {
		initialiserCategoriesParDefaut();
		String reqTable = "create table if not exists stock_produit_categorie ("
				+ "idcategorie int not null,"
				+ "codeproduit varchar(20) not null,"
				+ "stock_disponible int not null default " + STOCK_INITIAL_PAR_CATEGORIE + ","
				+ "date_reinitialisation date not null,"
				+ "primary key (idcategorie, codeproduit),"
				+ "constraint fk_stock_produit_categorie foreign key (idcategorie) references categorie(idcategorie)"
				+ ");";
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			unStat.execute(reqTable);
			for (int idCategorie = 1; idCategorie <= 4; idCategorie++) {
				String[] codesProduits = codesProduitsParCategorie(idCategorie);
				for (int i = 0; i < codesProduits.length; i++) {
					int stockReparti = stockInitialReparti(i, codesProduits.length);
					String reqInitProduit = "insert into stock_produit_categorie "
							+ "(idcategorie, codeproduit, stock_disponible, date_reinitialisation) values ("
							+ idCategorie + ", '" + echapper(codesProduits[i]) + "', "
							+ stockReparti + ", curdate()) "
							+ "on duplicate key update codeproduit = values(codeproduit) ;";
					unStat.execute(reqInitProduit);
				}
			}
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible d'initialiser le stock des categories.");
			exp.printStackTrace();
		}
	}

	private static void reinitialiserStockSiNouveauJour() {
		initialiserStockParDefaut();
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			for (int idCategorie = 1; idCategorie <= 4; idCategorie++) {
				String[] codesProduits = codesProduitsParCategorie(idCategorie);
				for (int i = 0; i < codesProduits.length; i++) {
					int stockReparti = stockInitialReparti(i, codesProduits.length);
					String reqResetProduit = "update stock_produit_categorie "
							+ "set stock_disponible = " + stockReparti + ", date_reinitialisation = curdate() "
							+ "where idcategorie = " + idCategorie
							+ " and codeproduit = '" + echapper(codesProduits[i]) + "'"
							+ " and date_reinitialisation < curdate() ;";
					unStat.executeUpdate(reqResetProduit);
				}
			}
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible de reinitialiser le stock quotidien.");
			exp.printStackTrace();
		}
	}

	private static void initialiserStructureCommandeCatalogue() {
		String reqAlter1 = "alter table commandef add column if not exists idcategorie int null;";
		String reqAlter2 = "alter table commandef add column if not exists codeproduit varchar(20) null;";
		String reqAlter3 = "alter table commandef add column if not exists designationproduit varchar(120) null;";
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			unStat.execute(reqAlter1);
			unStat.execute(reqAlter2);
			unStat.execute(reqAlter3);
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible de mettre a jour la structure de commandef.");
			exp.printStackTrace();
		}
	}

	public static void insertArticle (Article uneEts) {
		initialiserCategoriesParDefaut();
		String req = "insert into article values (null, '"
				+ uneEts.getDesignation()+"','" + uneEts.getQuantite() +"','"
				+ uneEts.getPrix()+"','" + uneEts.getEtat() + "','"
				+ uneEts.getIdfournisseur() + "','" + uneEts.getIdcategorie() + "') ; ";
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement(); 
			unStat.execute(req); 
			unStat.close(); 
			uneBdd.seDeConnecter();
		}
		catch(SQLException exp) {
			System.out.println("Impossible d'executer la requete : " + req);
			exp.printStackTrace();
		}
	}
	public static ArrayList<Article> selectArticle ( ) {
		String req = "select * from article ;";
		ArrayList<Article> lesArticles = new ArrayList<Article>();
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement(); 
			ResultSet desRes = unStat.executeQuery(req); 
			while(desRes.next())
			{
				Article unArt = new Article (desRes.getInt("idarticle"), desRes.getString("designation"), 
						desRes.getInt("quantite"), 
						desRes.getFloat("prix"), desRes.getString("etat"), desRes.getInt("idfournisseur"), 
						desRes.getInt("idcategorie"));
				lesArticles.add(unArt); 
			}
			unStat.close(); 
			uneBdd.seDeConnecter();
		}
		catch(SQLException exp) {
			System.out.println("Impossible d'executer la requete : " + req);
		}
		return lesArticles; 
	}

	public static ArrayList<Categorie> selectCategories() {
		initialiserCategoriesParDefaut();
		String req = "select * from categorie order by idcategorie ;";
		ArrayList<Categorie> lesCategories = new ArrayList<Categorie>();
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			ResultSet desRes = unStat.executeQuery(req);
			while (desRes.next()) {
				Categorie uneCategorie = new Categorie(desRes.getInt("idcategorie"), desRes.getString("libelle"));
				lesCategories.add(uneCategorie);
			}
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible d'executer la requete : " + req);
			exp.printStackTrace();
		}
		return lesCategories;
	}

	public static int totalQuantiteParCategorie(int idCategorie) {
		return stockDisponibleParCategorie(idCategorie);
	}

	public static int stockDisponibleParCategorie(int idCategorie) {
		reinitialiserStockSiNouveauJour();
		String req = "select coalesce(sum(stock_disponible), 0) as total "
				+ "from stock_produit_categorie where idcategorie = " + idCategorie + " ;";
		int total = 0;
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			ResultSet desRes = unStat.executeQuery(req);
			if (desRes.next()) {
				total = desRes.getInt("total");
			}
			desRes.close();
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible d'executer la requete : " + req);
			exp.printStackTrace();
		}
		return total;
	}

	public static int stockDisponibleParProduit(int idCategorie, String codeProduit) {
		reinitialiserStockSiNouveauJour();
		String req = "select coalesce(stock_disponible, 0) as total "
				+ "from stock_produit_categorie where idcategorie = " + idCategorie
				+ " and codeproduit = '" + echapper(codeProduit) + "' ;";
		int total = 0;
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			ResultSet desRes = unStat.executeQuery(req);
			if (desRes.next()) {
				total = desRes.getInt("total");
			}
			desRes.close();
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible d'executer la requete : " + req);
			exp.printStackTrace();
		}
		return total;
	}

	public static boolean decrementerStockProduit(int idCategorie, String codeProduit) {
		reinitialiserStockSiNouveauJour();
		String req = "update stock_produit_categorie "
				+ "set stock_disponible = stock_disponible - 1 "
				+ "where idcategorie = " + idCategorie
				+ " and codeproduit = '" + echapper(codeProduit) + "'"
				+ " and stock_disponible > 0 ;";
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			int nbMaj = unStat.executeUpdate(req);
			unStat.close();
			uneBdd.seDeConnecter();
			return nbMaj > 0;
		} catch (SQLException exp) {
			System.out.println("Impossible de decremeter le stock pour la categorie " + idCategorie);
			exp.printStackTrace();
		}
		return false;
	}

	private static int stockInitialReparti(int indexProduit, int nbProduitsCategorie) {
		if (nbProduitsCategorie <= 0) {
			return 0;
		}
		int base = STOCK_INITIAL_PAR_CATEGORIE / nbProduitsCategorie;
		int reste = STOCK_INITIAL_PAR_CATEGORIE % nbProduitsCategorie;
		return base + (indexProduit < reste ? 1 : 0);
	}

	private static String[] codesProduitsParCategorie(int idCategorie) {
		switch (idCategorie) {
		case 1:
			return new String[] { "PC001", "PC002", "PC003", "PC004" };
		case 2:
			return new String[] { "CNS001", "CNS002", "CNS003" };
		case 3:
			return new String[] { "MNT001", "MNT002", "MNT003", "MNT004" };
		case 4:
			return new String[] { "ACC001", "ACC002", "ACC003", "ACC004" };
		default:
			return new String[0];
		}
	}

	private static int stockMaxProduit(int idCategorie, String codeProduit) {
		String[] codesProduits = codesProduitsParCategorie(idCategorie);
		for (int i = 0; i < codesProduits.length; i++) {
			if (codesProduits[i].equalsIgnoreCase(codeProduit)) {
				return stockInitialReparti(i, codesProduits.length);
			}
		}
		return STOCK_INITIAL_PAR_CATEGORIE;
	}

	private static int idAdminExistant(int idAdminSouhaite) throws SQLException {
		String reqAdmin = "select idadmin from admin where idadmin = " + idAdminSouhaite + " limit 1 ;";
		String reqFallback = "select idadmin from admin order by idadmin limit 1 ;";
		Statement unStat = uneBdd.getConnexion().createStatement();
		ResultSet desRes = unStat.executeQuery(reqAdmin);
		if (desRes.next()) {
			int idTrouve = desRes.getInt("idadmin");
			desRes.close();
			unStat.close();
			return idTrouve;
		}
		desRes.close();
		ResultSet desResFallback = unStat.executeQuery(reqFallback);
		int idFallback = 0;
		if (desResFallback.next()) {
			idFallback = desResFallback.getInt("idadmin");
		}
		desResFallback.close();
		if (idFallback == 0) {
			String reqInsertAdmin = "insert into admin (nom, prenom, email, identifiant, mdp, tel, poste) values "
					+ "('Systeme', 'Catalogue', 'systeme@strikeo.local', 'systeme_catalogue', 'systeme', '', 'Auto') ;";
			unStat.executeUpdate(reqInsertAdmin, Statement.RETURN_GENERATED_KEYS);
			ResultSet cles = unStat.getGeneratedKeys();
			if (cles.next()) {
				idFallback = cles.getInt(1);
			}
			cles.close();
		}
		unStat.close();
		return idFallback;
	}

	public static void insertCommande(Commande uneCommande) {
		initialiserStructureCommandeCatalogue();
		String req = "insert into commandef (datecommande, prixtotal, adresselivraison, idadmin, idcategorie, codeproduit, designationproduit) values ('"
				+ uneCommande.getDatecommande() + "','" + uneCommande.getPrixtotal() + "','"
				+ echapper(uneCommande.getAdresselivraison()) + "','" + uneCommande.getIdadmin()
				+ "', null, null, null) ; ";
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			unStat.execute(req);
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible d'executer la requete : " + req);
		}
	}

	public static boolean commanderProduitEtCreerCommande(int idCategorie, String codeProduit, String designationProduit,
			float prixProduit, int idAdmin) {
		reinitialiserStockSiNouveauJour();
		initialiserStructureCommandeCatalogue();
		Connection connexion = null;
		Statement unStat = null;
		try {
			uneBdd.seConnecter();
			connexion = uneBdd.getConnexion();
			connexion.setAutoCommit(false);
			unStat = connexion.createStatement();
			int idAdminValide = idAdminExistant(idAdmin);
			if (idAdminValide <= 0) {
				connexion.rollback();
				connexion.setAutoCommit(true);
				unStat.close();
				uneBdd.seDeConnecter();
				return false;
			}

			String reqStock = "update stock_produit_categorie set stock_disponible = stock_disponible - 1 "
					+ "where idcategorie = " + idCategorie + " and codeproduit = '" + echapper(codeProduit)
					+ "' and stock_disponible > 0 ;";
			int nbMaj = unStat.executeUpdate(reqStock);
			if (nbMaj == 0) {
				connexion.rollback();
				connexion.setAutoCommit(true);
				unStat.close();
				uneBdd.seDeConnecter();
				return false;
			}

			String reqInsert = "insert into commandef (datecommande, prixtotal, adresselivraison, idadmin, idcategorie, codeproduit, designationproduit) values "
					+ "(curdate(), '" + prixProduit + "', 'Commande depuis catalogue', '" + idAdminValide + "', '"
					+ idCategorie + "', '" + echapper(codeProduit) + "', '" + echapper(designationProduit) + "') ;";
			unStat.executeUpdate(reqInsert);

			connexion.commit();
			connexion.setAutoCommit(true);
			unStat.close();
			uneBdd.seDeConnecter();
			return true;
		} catch (SQLException exp) {
			try {
				if (connexion != null) {
					connexion.rollback();
					connexion.setAutoCommit(true);
				}
			} catch (SQLException inner) {
				inner.printStackTrace();
			}
			System.out.println("Impossible de commander le produit " + codeProduit);
			exp.printStackTrace();
		}
		return false;
	}

	public static ArrayList<Commande> selectCommandes() {
		initialiserStructureCommandeCatalogue();
		String req = "select * from commandef ;";
		ArrayList<Commande> lesCommandes = new ArrayList<Commande>();
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			ResultSet desRes = unStat.executeQuery(req);
			while (desRes.next()) {
				Commande uneCommande = new Commande(desRes.getInt("idcommande"), desRes.getString("datecommande"),
						desRes.getFloat("prixtotal"), desRes.getString("adresselivraison"), desRes.getInt("idadmin"),
						desRes.getInt("idcategorie"), desRes.getString("codeproduit"),
						desRes.getString("designationproduit"));
				lesCommandes.add(uneCommande);
			}
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible d'executer la requete : " + req);
		}
		return lesCommandes;
	}

	public static void deleteCommande(int idCommande) {
		initialiserStructureCommandeCatalogue();
		String reqSelect = "select idcategorie, codeproduit from commandef where idcommande = " + idCommande + " ;";
		String reqDelete = "delete from commandef where idcommande = " + idCommande + " ;";
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			ResultSet desRes = unStat.executeQuery(reqSelect);
			int idCategorie = 0;
			String codeProduit = null;
			if (desRes.next()) {
				idCategorie = desRes.getInt("idcategorie");
				codeProduit = desRes.getString("codeproduit");
			}
			desRes.close();

			unStat.execute(reqDelete);
			if (idCategorie > 0 && codeProduit != null && !codeProduit.isBlank()) {
				int stockMax = stockMaxProduit(idCategorie, codeProduit);
				String reqRemiseStock = "update stock_produit_categorie "
						+ "set stock_disponible = least(stock_disponible + 1, " + stockMax + ") "
						+ "where idcategorie = " + idCategorie + " and codeproduit = '"
						+ echapper(codeProduit) + "' ;";
				unStat.executeUpdate(reqRemiseStock);
			}
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible de supprimer la commande : " + idCommande);
		}
	}

	public static void deleteArticle(int idArticle) {
		String req = "delete from article where idarticle = " + idArticle + " ;";
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			unStat.execute(req);
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible d'executer la requete : " + req);
		}
	}
	
	
	public static ArrayList<Fournisseur> selectFournisseurs() {
        String req = "SELECT * FROM fournisseur;";
        ArrayList<Fournisseur> lesFournisseurs = new ArrayList<>();

        try {
            // Connexion à la BDD
            uneBdd.seConnecter();  // Assure-toi que uneBdd est ton objet de gestion BDD
            Statement unStat = uneBdd.getConnexion().createStatement();
            ResultSet desRes = unStat.executeQuery(req);

            // Parcours du résultat
            while (desRes.next()) {
                Fournisseur unFournisseur = new Fournisseur(
                        desRes.getInt("idfournisseur"),
                        desRes.getString("nom"),
                        desRes.getString("adresse"),
                        desRes.getString("email"),
                        desRes.getString("mdp"),
                        desRes.getString("tel")
                );
                lesFournisseurs.add(unFournisseur);
            }
            

            // Fermeture des ressources
            unStat.close();
            uneBdd.seDeConnecter();
        } catch (SQLException exp) {
            System.out.println("Impossible d'exécuter la requête : " + req);
            exp.printStackTrace();
        }

        return lesFournisseurs;
    }

	public static int insertFournisseur(Fournisseur unFournisseur) {
		String req = "insert into fournisseur values (null, '" + unFournisseur.getNom() + "','"
				+ unFournisseur.getAdresse() + "','" + unFournisseur.getEmail() + "','"
				+ unFournisseur.getMdp() + "','" + unFournisseur.getTel() + "') ; ";
		int idGenere = 0;
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			// On récupère l'id auto-généré pour relier ensuite les produits.
			unStat.executeUpdate(req, Statement.RETURN_GENERATED_KEYS);
			ResultSet cles = unStat.getGeneratedKeys();
			if (cles.next()) {
				idGenere = cles.getInt(1);
			}
			cles.close();
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible d'executer la requete : " + req);
		}
		return idGenere;
	}

	public static void deleteFournisseur(int idFournisseur) {
		String req = "delete from fournisseur where idfournisseur = " + idFournisseur + " ;";
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			unStat.execute(req);
			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Impossible d'executer la requete : " + req);
		}
	}

	public static void attribuerProduitsPredefinis(int idFournisseur, ArrayList<ProduitPredefini> produits) {
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();

			for (ProduitPredefini produit : produits) {
				String designationEsc = echapper(produit.getDesignation());
				// Vérifie si le produit existe déjà (même désignation + même catégorie).
				String reqExiste = "select idarticle from article where designation = '" + designationEsc
						+ "' and idcategorie = " + produit.getIdcategorie() + " limit 1 ;";
				ResultSet desRes = unStat.executeQuery(reqExiste);
				if (desRes.next()) {
					// Produit existant : on réattribue simplement le fournisseur.
					int idArticle = desRes.getInt("idarticle");
					String reqMaj = "update article set idfournisseur = " + idFournisseur + " where idarticle = "
							+ idArticle + " ;";
					unStat.execute(reqMaj);
				} else {
					// Produit absent : on le crée directement avec ce fournisseur.
					String reqInsert = "insert into article values (null, '" + designationEsc + "', '"
							+ produit.getQuantite() + "','" + produit.getPrix() + "','" + echapper(produit.getEtat())
							+ "','" + idFournisseur + "','" + produit.getIdcategorie() + "') ; ";
					unStat.execute(reqInsert);
				}
				desRes.close();
			}

			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Erreur attribution produits predefinis au fournisseur : " + idFournisseur);
			exp.printStackTrace();
		}
	}

	public static Fournisseur connexionFournisseur(String email, String mdp) {
	    Fournisseur unFournisseur = null;
	    String req = "SELECT * FROM fournisseur WHERE email = '" + email + "' AND mdp = '" + mdp + "' LIMIT 1;";
	    
	    try {
	        uneBdd.seConnecter();
	        Statement unStat = uneBdd.getConnexion().createStatement();
	        ResultSet desRes = unStat.executeQuery(req);

	        if (desRes.next()) {
	            unFournisseur = new Fournisseur(
	                desRes.getInt("idfournisseur"),
	                desRes.getString("nom"),
	                desRes.getString("adresse"),
	                desRes.getString("email"),
	                desRes.getString("mdp"),
	                desRes.getString("tel")
	            );
	            
	        }

	        unStat.close();
	        uneBdd.seDeConnecter();
	    } catch (SQLException exp) {
	        System.out.println("Erreur connexion fournisseur : " + req);
	        exp.printStackTrace();
	    }

	    return unFournisseur;
	}

	public static String connexionAdmin(String identifiant, String mdp) {
		String nomComplet = null;
		String req = "SELECT nom, prenom FROM admin WHERE identifiant = '" + identifiant
				+ "' AND mdp = '" + mdp + "' LIMIT 1;";

		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getConnexion().createStatement();
			ResultSet desRes = unStat.executeQuery(req);

			if (desRes.next()) {
				String nom = desRes.getString("nom");
				String prenom = desRes.getString("prenom");
				nomComplet = ((prenom != null ? prenom : "") + " " + (nom != null ? nom : "")).trim();
				if (nomComplet.isEmpty()) {
					nomComplet = identifiant;
				}
			}

			unStat.close();
			uneBdd.seDeConnecter();
		} catch (SQLException exp) {
			System.out.println("Erreur connexion admin : " + req);
			exp.printStackTrace();
		}

		return nomComplet;
	}

}