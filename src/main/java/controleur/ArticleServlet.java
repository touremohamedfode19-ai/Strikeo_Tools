package controleur;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Articles")
public class ArticleServlet extends HttpServlet {
    /**
     * Point d'entrée unique pour gérer la création et la suppression
     * d'articles depuis la page JSP.
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("delete".equals(action)) {
            // Suppression ciblée depuis le bouton "Supprimer" de la ligne.
            int id = Integer.parseInt(request.getParameter("idarticle"));
            Controleur.deleteArticle(id);
        } else {
            // Création d'un nouvel article à partir du formulaire.
            String designation = request.getParameter("designation");
            int quantite = Integer.parseInt(request.getParameter("quantite"));
            float prix = Float.parseFloat(request.getParameter("prix"));
            String etat = request.getParameter("etat");
            int idfournisseur = Integer.parseInt(request.getParameter("idfournisseur"));
            int idcategorie = Integer.parseInt(request.getParameter("idcategorie"));

            Article unArt = new Article(designation, quantite, prix, etat, idfournisseur, idcategorie);
            Controleur.insertArticle(unArt);
        }

        // Retour sur la liste pour voir immédiatement le résultat.
        response.sendRedirect("index.jsp?unePage=2");
    }
}
