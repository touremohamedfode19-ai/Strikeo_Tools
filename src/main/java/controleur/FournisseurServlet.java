package controleur;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Fournisseurs")
public class FournisseurServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	/**
	 * Gère la création/suppression d'un fournisseur puis, à la création,
	 * l'attribution automatique des produits prédéfinis correspondants.
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		if ("delete".equals(action)) {
			// Suppression d'un fournisseur existant.
			int id = Integer.parseInt(request.getParameter("idfournisseur"));
			Controleur.deleteFournisseur(id);
		} else {
			// Lecture des champs de création du fournisseur.
			String nom = request.getParameter("nom");
			String adresse = request.getParameter("adresse");
			String email = request.getParameter("email");
			String mdp = request.getParameter("mdp");
			String tel = request.getParameter("tel");

			// Produits proposés dans le menu déroulant (optionnel).
			String[] codesProduits = request.getParameterValues("produitsPredefinis");

			Fournisseur unFournisseur = new Fournisseur(nom, adresse, email, mdp, tel);
			int idNouveauFournisseur = Controleur.insertFournisseur(unFournisseur);
			if (idNouveauFournisseur > 0) {
				// Attribution des produits au nouveau fournisseur.
				Controleur.attribuerProduitsPredefinisAuFournisseur(idNouveauFournisseur, nom, codesProduits);
			}
		}

		// Rafraîchit la page fournisseurs avec les données mises à jour.
		response.sendRedirect("index.jsp?unePage=4");
	}
}
