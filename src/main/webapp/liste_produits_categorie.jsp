<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="controleur.Controleur" %>
<%
    String cssVersion = "20260417-1535";
    if (session.getAttribute("identifiant") == null) {
        response.sendRedirect("index.jsp");
        return;
    }
    String categorie = request.getParameter("categorie");
    if (categorie == null || categorie.isBlank()) {
        categorie = "pc_gamer";
    }
    categorie = categorie.trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_]", "");

    String titreCatalogue = "Catalogue";
    List<String[]> produits = new ArrayList<>();
    int idCategorie = 1;

    switch (categorie) {
        case "pc_gamer":
            titreCatalogue = "PC Gamer";
            idCategorie = 1;
            produits.add(new String[] { "PC001", "Tour RTX 4070 — Ryzen 7", "1 899 €", "https://images.unsplash.com/photo-1587202372775-e229f172b9d7?auto=format&fit=crop&w=1200&q=80", "GameTech Pro" });
            produits.add(new String[] { "PC002", "PC portable 17\" — RTX 4060", "1 249 €", "https://images.unsplash.com/photo-1603302576837-37561b2e2302?auto=format&fit=crop&w=1200&q=80", "GameTech Pro" });
            produits.add(new String[] { "PC003", "Mini-PC gaming", "899 €", "https://images.unsplash.com/photo-1587831990711-23ca6441447b?auto=format&fit=crop&w=1200&q=80", "GameTech Pro" });
            produits.add(new String[] { "PC004", "Station e-sport complète", "2 450 €", "https://images.unsplash.com/photo-1598550476439-6847785fcea6?auto=format&fit=crop&w=1200&q=80", "GameTech Pro" });
            break;
        case "consoles":
            titreCatalogue = "Consoles";
            idCategorie = 2;
            produits.add(new String[] { "CNS001", "Console nouvelle génération", "549 €", "https://images.unsplash.com/photo-1486401899868-0e435ed85128?auto=format&fit=crop&w=1200&q=80", "ConsoleWorld" });
            produits.add(new String[] { "CNS002", "Pack famille + jeu", "629 €", "https://images.unsplash.com/photo-1622297845775-5ff3fef71d13?auto=format&fit=crop&w=1200&q=80", "ConsoleWorld" });
            produits.add(new String[] { "CNS003", "Console portable OLED", "419 €", "https://images.unsplash.com/photo-1606144042614-b2417e99c4e3?auto=format&fit=crop&w=1200&q=80", "ConsoleWorld" });
            break;
        case "manettes":
            titreCatalogue = "Manettes";
            idCategorie = 3;
            produits.add(new String[] { "MNT001", "Manette sans fil pro", "69 €", "https://images.unsplash.com/photo-1612287230202-1ff1d85d1bdf?auto=format&fit=crop&w=1200&q=80", "ControlX" });
            produits.add(new String[] { "MNT002", "Manette compétition", "89 €", "https://images.unsplash.com/photo-1621259182978-fbf93132d53d?auto=format&fit=crop&w=1200&q=80", "ControlX" });
            produits.add(new String[] { "MNT003", "Kit 2 manettes", "119 €", "https://images.unsplash.com/photo-1580327344181-c1163234e5a0?auto=format&fit=crop&w=1200&q=80", "ControlX" });
            produits.add(new String[] { "MNT004", "Volant + pédales", "199 €", "https://images.unsplash.com/photo-1616348436168-de43ad0db179?auto=format&fit=crop&w=1200&q=80", "ControlX" });
            break;
        case "accessoires":
            titreCatalogue = "Accessoires";
            idCategorie = 4;
            produits.add(new String[] { "ACC001", "Casque 7.1 surround", "129 €", "https://images.unsplash.com/photo-1599669454699-248893623440?auto=format&fit=crop&w=1200&q=80", "GearPulse" });
            produits.add(new String[] { "ACC002", "Clavier mécanique RGB", "99 €", "https://images.unsplash.com/photo-1618384887929-16ec33fab9ef?auto=format&fit=crop&w=1200&q=80", "GearPulse" });
            produits.add(new String[] { "ACC003", "Souris 25k DPI", "79 €", "https://images.unsplash.com/photo-1527814050087-3793815479db?auto=format&fit=crop&w=1200&q=80", "GearPulse" });
            produits.add(new String[] { "ACC004", "Tapis XXL", "39 €", "https://images.unsplash.com/photo-1542751371-adc38448a05e?auto=format&fit=crop&w=1200&q=80", "GearPulse" });
            break;
        default:
            categorie = "pc_gamer";
            titreCatalogue = "PC Gamer";
            idCategorie = 1;
            produits.add(new String[] { "PC001", "Tour RTX 4070 — Ryzen 7", "1 899 €", "https://images.unsplash.com/photo-1587202372775-e229f172b9d7?auto=format&fit=crop&w=1200&q=80", "GameTech Pro" });
            produits.add(new String[] { "PC002", "PC portable 17\" — RTX 4060", "1 249 €", "https://images.unsplash.com/photo-1603302576837-37561b2e2302?auto=format&fit=crop&w=1200&q=80", "GameTech Pro" });
            break;
    }

    int stockDisponible = Controleur.stockDisponibleParCategorie(idCategorie);
    String statutCommande = request.getParameter("commande");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title><%= titreCatalogue %> — STRIKEO STOCK</title>
<link rel="stylesheet" href="css/style.css?v=<%= cssVersion %>">
<link rel="icon" type="image/png" href="images/strikeo_brand.png">
<link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&family=Roboto:wght@400;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="app-shell">
<%@ include file="vue/header.jsp" %>
<main class="app-content">
    <section class="catalog-intro">
        <p class="catalog-back"><a href="index.jsp?unePage=1" class="nav-btn">← Retour au tableau de bord</a></p>
        <h2 class="catalog-title"><%= titreCatalogue %></h2>
        <p class="catalog-sub">Stock de la catégorie : <strong><%= stockDisponible %></strong> / 50</p>
        <% if ("ok".equals(statutCommande)) { %>
            <p class="catalog-sub">Commande validee. Le stock a ete decrementee d'une unite.</p>
        <% } else if ("rupture".equals(statutCommande)) { %>
            <p class="catalog-sub">Stock epuise : impossible de commander pour le moment.</p>
        <% } %>
    </section>

    <section class="catalog-grid">
        <% for (String[] p : produits) {
            String codeProduit = p[0];
            String nom = p[1];
            String prix = p[2];
            String imgUrl = p[3];
            String fournisseur = p[4];
            int stockProduit = Controleur.stockDisponibleParProduit(idCategorie, codeProduit);
        %>
        <article class="product-card card-glass">
            <div class="product-thumb">
                <img src="<%= imgUrl %>" alt="<%= nom %>" loading="lazy" width="400" height="260">
            </div>
            <div class="product-info">
                <h3 class="product-name"><%= nom %></h3>
                <p class="product-price"><%= prix %></p>
                <p class="product-supplier">Fournisseur : <%= fournisseur %></p>
                <p class="product-supplier">Stock : <%= stockProduit %></p>
                <% if (stockProduit > 0) { %>
                    <form method="post" action="Commandes" class="order-form">
                        <input type="hidden" name="action" value="commanderProduit">
                        <input type="hidden" name="categorie" value="<%= categorie %>">
                        <input type="hidden" name="codeproduit" value="<%= codeProduit %>">
                        <button type="submit" class="btn-order">Commander</button>
                    </form>
                <% } else { %>
                    <button type="button" class="btn-order btn-order-disabled" disabled>Stock epuise</button>
                <% } %>
            </div>
        </article>
        <% } %>
    </section>
</main>
<footer class="app-footer">© 2026 STRIKEO TOOLS — Tous droits réservés</footer>
</div>

</body>
</html>
