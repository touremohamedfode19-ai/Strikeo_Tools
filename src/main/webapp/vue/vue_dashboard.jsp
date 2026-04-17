<%@ page import="java.util.ArrayList" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="controleur.*" %>
<%
    ArrayList<Commande> lesCommandesDashboard = Controleur.selectCommandes();
    int nbCommandesAujourdhui = 0;
    String dateDuJour = LocalDate.now().toString();
    int pcDisponibles = Controleur.totalQuantiteParCategorie(1);
    int consolesDisponibles = Controleur.totalQuantiteParCategorie(2);
    int manettesDisponibles = Controleur.totalQuantiteParCategorie(3);
    int accessoiresDisponibles = Controleur.totalQuantiteParCategorie(4);
    int pcOccupes = 50 - pcDisponibles;
    int consolesReservees = 50 - consolesDisponibles;

    for (Commande uneCommande : lesCommandesDashboard) {
        if (dateDuJour.equals(uneCommande.getDatecommande())) {
            nbCommandesAujourdhui++;
        }
    }
%>
<div class="dashboard-container management-page">
    <section class="greeting card-glass">
        <h2>Bienvenue <span class="admin-name"><%= session.getAttribute("nom") != null ? session.getAttribute("nom") : "Admin" %></span></h2>
        <p>G&eacute;rez rapidement tout votre mat&eacute;riel gaming depuis un seul espace.</p>
    </section>

    <section class="stock-grid">
        <div class="stock-item card-glass">
            <div class="stock-icon pc"></div>
            <h3>PC Gamer</h3>
            <p><%= pcDisponibles %> disponibles</p>
            <a href="index.jsp?unePage=6&amp;categorie=pc_gamer" class="btn-interactive">Voir le stock</a>
        </div>
        <div class="stock-item card-glass">
            <div class="stock-icon console"></div>
            <h3>Consoles</h3>
            <p><%= consolesDisponibles %> disponibles</p>
            <a href="index.jsp?unePage=6&amp;categorie=consoles" class="btn-interactive">Voir le stock</a>
        </div>
        <div class="stock-item card-glass">
            <div class="stock-icon controller"></div>
            <h3>Manettes</h3>
            <p><%= manettesDisponibles %> disponibles</p>
            <a href="index.jsp?unePage=6&amp;categorie=manettes" class="btn-interactive">Voir le stock</a>
        </div>
        <div class="stock-item card-glass">
            <div class="stock-icon accessory"></div>
            <h3>Accessoires</h3>
            <p><%= accessoiresDisponibles %> disponibles</p>
            <a href="index.jsp?unePage=6&amp;categorie=accessoires" class="btn-interactive">Voir le stock</a>
        </div>
    </section>

    <section class="stats">
        <div class="stat-card card-glass">
            <h4>Commandes aujourd'hui</h4>
            <p><%= nbCommandesAujourdhui %></p>
        </div>
        <div class="stat-card card-glass">
            <h4>PC occupes</h4>
            <p><%= pcOccupes %></p>
        </div>
        <div class="stat-card card-glass">
            <h4>Consoles reservees</h4>
            <p><%= consolesReservees %></p>
        </div>
    </section>
</div>
