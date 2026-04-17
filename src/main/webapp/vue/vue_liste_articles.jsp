<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="controleur.*" %>

<div class="management-page">
  <div class="form-page-header">
    <div>
      <h1 class="page-title">Gestion des Articles</h1>
      <p class="page-subtitle">Ajoutez et supprimez vos articles avec un visuel homogène et moderne.</p>
    </div>
    <a href="index.jsp?unePage=1" class="btn-back-list">← Retour au tableau de bord</a>
  </div>

  <div class="form-container card-glass">
    <h2>Ajouter un article</h2>
    <%
      ArrayList<Fournisseur> lesFournisseursForm = Controleur.selectFournisseurs();
      ArrayList<Categorie> lesCategoriesForm = Controleur.selectCategories();
    %>
    <form method="post" action="Articles" class="pretty-form">
      <div class="form-grid">
        <div class="form-field span-2">
          <label for="designation">Désignation</label>
          <input id="designation" type="text" name="designation" placeholder="Nom de l'article" required>
        </div>
        <div class="form-field">
          <label for="quantite">Quantité</label>
          <input id="quantite" type="number" name="quantite" placeholder="Quantité" required>
        </div>
        <div class="form-field">
          <label for="prix">Prix</label>
          <input id="prix" type="number" step="0.01" name="prix" placeholder="Prix" required>
        </div>
        <div class="form-field span-2">
          <label for="etat">État</label>
          <input id="etat" type="text" name="etat" placeholder="État de l'article" required>
        </div>
        <div class="form-field">
          <label for="idfournisseur">Fournisseur</label>
          <select id="idfournisseur" name="idfournisseur" required>
            <% for (Fournisseur unFour : lesFournisseursForm) { %>
              <option value="<%= unFour.getIdFournisseur() %>"><%= unFour.getNom() %> (ID <%= unFour.getIdFournisseur() %>)</option>
            <% } %>
          </select>
        </div>
        <div class="form-field">
          <label for="idcategorie">Catégorie</label>
          <select id="idcategorie" name="idcategorie" required>
            <% for (Categorie uneCat : lesCategoriesForm) { %>
              <option value="<%= uneCat.getIdcategorie() %>"><%= uneCat.getLibelle() %> (ID <%= uneCat.getIdcategorie() %>)</option>
            <% } %>
          </select>
        </div>
      </div>

      <div class="form-actions">
        <button class="btn-primary" type="submit">Enregistrer</button>
        <button class="btn-primary" type="reset">Reinitialiser</button>
      </div>
    </form>
    <% if (lesFournisseursForm.isEmpty()) { %>
      <p class="form-help">Aucun fournisseur trouvé. Crée d'abord un fournisseur pour pouvoir ajouter un article.</p>
    <% } %>
  </div>

  <%
      ArrayList<Article> lesArticles = Controleur.selectArticles();
  %>

  <div class="table-wrapper">
    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Désignation</th>
          <th>Quantité</th>
          <th>Prix</th>
          <th>État</th>
          <th>ID Fournisseur</th>
          <th>ID Catégorie</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        <%
          for (Article unArt : lesArticles) {
        %>
        <tr>
          <td><%= unArt.getIdarticle() %></td>
          <td><%= unArt.getDesignation() %></td>
          <td><%= unArt.getQuantite() %></td>
          <td><%= unArt.getPrix() %></td>
          <td><%= unArt.getEtat() %></td>
          <td><%= unArt.getIdfournisseur() %></td>
          <td><%= unArt.getIdcategorie() %></td>
          <td>
            <form method="post" action="Articles">
              <input type="hidden" name="action" value="delete">
              <input type="hidden" name="idarticle" value="<%= unArt.getIdarticle() %>">
              <button type="submit" class="btn-delete">Supprimer</button>
            </form>
          </td>
        </tr>
        <%
          }
        %>
      </tbody>
    </table>
  </div>
</div>
