<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="controleur.*" %>
<%@ page import="java.util.ArrayList" %>
<%
    int unePage = 0; // déclaration de la variable
    String erreurConnexion = null;
    String cssVersion = "20260417-1535";
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>STRIKEO STOCK</title>
<link rel="stylesheet" href="css/style.css?v=<%= cssVersion %>">
<link rel="icon" type="image/png" href="images/strikeo_brand.png">
</head>
<body class="<%= (session.getAttribute("identifiant") == null) ? "auth-page" : "" %>">

<%
    if(request.getParameter("seConnecter") != null){
    	// Récupération des valeurs du formulaire
        String identifiant = request.getParameter("identifiant");
        String mdp = request.getParameter("mdp");
		 
        // Appel à la BDD pour vérifier le compte
        String nomAdmin = Controleur.connexionAdmin(identifiant, mdp);

        if (nomAdmin != null) {
            // Création de la session
            session.setAttribute("identifiant", identifiant);
            session.setAttribute("nom", nomAdmin);
            
            // Redirection vers la page d'accueil
            response.sendRedirect("index.jsp?unePage=1");
        } else {
            erreurConnexion = "Connexion impossible, veuillez vérifier les identifiants.";
        }
 
    }

    if(request.getParameter("unePage") != null){
        unePage = Integer.parseInt(request.getParameter("unePage"));
    }

    if (session.getAttribute("identifiant") == null) {
%>
    <div class="background">
        <div class="stars"></div>
        <div class="stars"></div>
        <div class="stars"></div>
    </div>
    <%
        if (erreurConnexion != null) {
            request.setAttribute("erreurConnexion", erreurConnexion);
        }
    %>
    <jsp:include page="vue/vue_connexion.jsp" />
<%
    } else {
%>
<div class="app-shell">
    <%@ include file="vue/header.jsp" %>
    <main class="app-content">

<%
    if (unePage == 0) {
        unePage = 1;
    }
%>

<%
    switch(unePage){
        case 1: %>
            <jsp:include page="dashboard.jsp" /> 
        <% break;
        case 2: %>
            <jsp:include page="liste_articles.jsp" /> 
        <% break;
        case 3: %>
            <jsp:include page="liste_commandes.jsp" /> 
        <% break;
        case 4: %>
            <jsp:include page="liste_fournisseurs.jsp" /> 
        <% break;
        case 5:
        	session.invalidate (); 
        	%>
            <p>Vous avez été déconnecté. Merci de votre visite.</p>
            
        <% 
        response.sendRedirect("index.jsp");
        break;
        case 6: {
            String catNav = request.getParameter("categorie");
            if (catNav == null || catNav.isBlank()) {
                catNav = "pc_gamer";
            }
            response.sendRedirect("liste_produits_categorie.jsp?categorie=" + java.net.URLEncoder.encode(catNav, java.nio.charset.StandardCharsets.UTF_8));
            break;
        }
    }
%>

    </main>
    <footer class="app-footer">
        © 2026 STRIKEO TOOLS — Tous droits réservés
    </footer>
</div>
<%
    }
%>
</body>
</html>
