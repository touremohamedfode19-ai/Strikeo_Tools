package controleur;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Commandes")
public class CommandeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		if ("commanderProduit".equals(action)) {
			String categorie = request.getParameter("categorie");
			String codeProduit = request.getParameter("codeproduit");
			int idAdmin = 1;
			try {
				String idAdminParam = request.getParameter("idadmin");
				if (idAdminParam != null && !idAdminParam.isBlank()) {
					idAdmin = Integer.parseInt(idAdminParam);
				}
			} catch (NumberFormatException exp) {
				idAdmin = 1;
			}
			boolean commandeValidee = Controleur.commanderDepuisCatalogue(categorie, codeProduit, idAdmin);
			String statut = commandeValidee ? "ok" : "rupture";
			String cat = (categorie == null || categorie.isBlank()) ? "pc_gamer" : categorie;
			response.sendRedirect("liste_produits_categorie.jsp?categorie="
					+ URLEncoder.encode(cat, StandardCharsets.UTF_8.name())
					+ "&commande=" + statut);
			return;
		} else if ("delete".equals(action)) {
			int id = Integer.parseInt(request.getParameter("idcommande"));
			Controleur.deleteCommande(id);
		} else {
			String datecommande = request.getParameter("datecommande");
			float prixtotal = Float.parseFloat(request.getParameter("prixtotal"));
			String adresselivraison = request.getParameter("adresselivraison");
			int idadmin = Integer.parseInt(request.getParameter("idadmin"));

			Commande uneCommande = new Commande(datecommande, prixtotal, adresselivraison, idadmin);
			Controleur.insertCommande(uneCommande);
		}

		response.sendRedirect("index.jsp?unePage=3");
	}
}
