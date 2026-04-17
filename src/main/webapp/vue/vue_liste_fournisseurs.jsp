<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="controleur.Fournisseur" %>
<%@ page import="controleur.Controleur" %>
<%@ page import="controleur.ProduitPredefini" %>

<div class="management-page">
  <div class="form-page-header">
    <div>
      <h1 class="page-title">Gestion des Fournisseurs</h1>
      <p class="page-subtitle">Interface harmonisée pour gérer vos partenaires fournisseurs.</p>
    </div>
    <a href="index.jsp?unePage=1" class="btn-back-list">← Retour au tableau de bord</a>
  </div>

  <div class="form-container card-glass">
    <h2>Ajouter un fournisseur</h2>
    <%
      ArrayList<ProduitPredefini> produitsPredefinis = Controleur.getProduitsPredefinis();
    %>
    <form method="post" action="Fournisseurs" class="pretty-form">
      <div class="form-grid">
        <div class="form-field span-2">
          <label for="nom">Nom</label>
          <input id="nom" type="text" name="nom" placeholder="Nom du fournisseur" required>
        </div>
        <div class="form-field span-2">
          <label for="adresse">Adresse</label>
          <input id="adresse" type="text" name="adresse" placeholder="Adresse" required>
        </div>
        <div class="form-field">
          <label for="email">Email</label>
          <input id="email" type="email" name="email" placeholder="Email" required>
        </div>
        <div class="form-field">
          <label for="mdp">Mot de passe</label>
          <input id="mdp" type="password" name="mdp" placeholder="Mot de passe" required>
        </div>
        <div class="form-field span-2">
          <label for="tel">Téléphone</label>
          <input id="tel" type="text" name="tel" placeholder="Téléphone" required>
        </div>

        <div class="form-field span-2">
          <label for="produitsPredefinis">Produits trouvés pour ce fournisseur (menu déroulant)</label>
          <select id="produitsPredefinis" name="produitsPredefinis" multiple size="6">
            <% for (ProduitPredefini produit : produitsPredefinis) { %>
              <option value="<%= produit.getCode() %>" data-fournisseur="<%= produit.getFournisseurNom().toLowerCase() %>">
                <%= produit.getDesignation() %> — <%= produit.getPrix() %> €
              </option>
            <% } %>
          </select>
          <p class="form-help">
            Astuce : saisis un nom fournisseur prédéfini (ex: GameTech Pro, ConsoleWorld, ControlX, GearPulse).
            Les produits correspondants seront proposés et attribués automatiquement.
          </p>
        </div>
      </div>

      <div class="form-actions">
        <button class="btn-primary" type="submit">Enregistrer</button>
        <button class="btn-primary" type="reset">Reinitialiser</button>
      </div>
    </form>
  </div>

  <%
    ArrayList<Fournisseur> lesFournisseurs = Controleur.selectFournisseurs();
  %>

  <div class="table-wrapper">
    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Nom</th>
          <th>Adresse</th>
          <th>Email</th>
          <th>MDP</th>
          <th>Téléphone</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        <%
          for (Fournisseur unFour : lesFournisseurs) {
        %>
        <tr>
          <td><%= unFour.getIdFournisseur() %></td>
          <td><%= unFour.getNom() %></td>
          <td><%= unFour.getAdresse() %></td>
          <td><%= unFour.getEmail() %></td>
          <td><%= unFour.getMdp() %></td>
          <td><%= unFour.getTel() %></td>
          <td>
            <form method="post" action="Fournisseurs">
              <input type="hidden" name="action" value="delete">
              <input type="hidden" name="idfournisseur" value="<%= unFour.getIdFournisseur() %>">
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

<script>
  (function() {
    const inputNom = document.getElementById("nom");
    const selectProduits = document.getElementById("produitsPredefinis");
    if (!inputNom || !selectProduits) return;

    const options = Array.from(selectProduits.options);

    function filtrerProduits() {
      const nom = (inputNom.value || "").trim().toLowerCase();
      let visibleCount = 0;

      options.forEach(option => {
        const fournisseur = option.getAttribute("data-fournisseur") || "";
        const visible = nom.length > 0 && fournisseur === nom;
        option.hidden = !visible;
        option.selected = visible;
        if (visible) visibleCount++;
      });

      if (visibleCount === 0) {
        selectProduits.selectedIndex = -1;
      }
    }

    inputNom.addEventListener("input", filtrerProduits);
    filtrerProduits();
  })();
</script>