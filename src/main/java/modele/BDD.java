package modele;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe BDD
 * Gère la connexion à la base de données MySQL
 * 
 * Exemple d'utilisation :
 * BDD uneBdd = new BDD("localhost", "ma_base", "root", "");
 * uneBdd.chargerPilote();
 * uneBdd.seConnecter();
 * Connection conn = uneBdd.getConnexion();
 */
public class BDD {

    // 🔹 Attributs de connexion
    private String serveur;
    private String bdd;
    private String user;
    private String mdp;
    private Connection uneConnexion;

    // 🔹 Constructeur
    public BDD(String serveur, String bdd, String user, String mdp) {
        this.serveur = serveur;
        this.bdd = bdd;
        this.user = user;
        this.mdp = mdp;
        this.uneConnexion = null;
    }

    // 🔹 Chargement du pilote JDBC
    public void chargerPilote() {
        try {
            // Nouveau driver pour MySQL 8+
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ Pilote chargé avec succès !");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Erreur : Pilote MySQL introuvable !");
        }
    }

    // 🔹 Connexion à la base de données
    public void seConnecter() {
    	this.chargerPilote();
        String url = "jdbc:mysql://" + this.serveur + "/" + this.bdd
                   + "?useSSL=false&serverTimezone=UTC";

        try {
            this.uneConnexion = DriverManager.getConnection(url, this.user, this.mdp);
            System.out.println("✅ Connexion réussie à la base : " + this.bdd);
        } catch (SQLException e) {
            System.out.println("❌ Erreur de connexion à la base !");
            e.printStackTrace();
        }
    }

    // 🔹 Déconnexion propre
    public void seDeConnecter() {
        try {
            if (this.uneConnexion != null && !this.uneConnexion.isClosed()) {
                this.uneConnexion.close();
                System.out.println("🔒 Connexion fermée avec succès.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Impossible de fermer la connexion.");
        }
    }

    // 🔹 Getter pour la connexion active
    public Connection getConnexion() {
        return this.uneConnexion;
    }
}
