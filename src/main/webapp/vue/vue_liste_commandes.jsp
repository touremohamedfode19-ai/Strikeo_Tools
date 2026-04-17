<%@ page import="java.util.ArrayList" %>
<%@ page import="controleur.*" %>
<div class="management-page">
  <div class="form-page-header">
    <div>
      <h1 class="page-title">Gestion des Commandes</h1>
      <p class="page-subtitle">Interface moderne de suivi et de préparation des commandes.</p>
    </div>
    <a href="index.jsp?unePage=1" class="btn-back-list">← Retour au tableau de bord</a>
  </div>

  <div class="form-container card-glass">
    <h2>Ajouter une commande</h2>
    <form method="post" action="Commandes" class="pretty-form">
      <div class="form-grid">
        <div class="form-field">
          <label for="dateCommande">Date de commande</label>
          <input id="dateCommande" type="date" name="datecommande" required>
        </div>
        <div class="form-field">
          <label for="prixTotal">Prix total</label>
          <input id="prixTotal" type="number" step="0.01" name="prixtotal" placeholder="Prix total" required>
        </div>
        <div class="form-field span-2">
          <label for="adresseLivraison">Adresse de livraison</label>
          <input id="adresseLivraison" type="text" name="adresselivraison" placeholder="Adresse" required>
        </div>
        <div class="form-field span-2">
          <label for="idAdmin">ID Admin</label>
          <input id="idAdmin" type="number" name="idadmin" placeholder="ID admin" required>
        </div>
      </div>

      <div class="form-actions">
        <button class="btn-primary" type="submit">Enregistrer</button>
        <button class="btn-primary" type="reset">Reinitialiser</button>
      </div>
    </form>
  </div>

  <%
    ArrayList<Commande> lesCommandes = Controleur.selectCommandes();
  %>

  <div class="table-wrapper">
    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Date</th>
          <th>Produit</th>
          <th>Prix Total</th>
          <th>Adresse Livraison</th>
          <th>ID Admin</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        <%
          for (Commande uneCommande : lesCommandes) {
        %>
        <tr>
          <td><%= uneCommande.getIdcommande() %></td>
          <td><%= uneCommande.getDatecommande() %></td>
          <td>
            <%= (uneCommande.getDesignationproduit() != null && !uneCommande.getDesignationproduit().isBlank())
                ? uneCommande.getDesignationproduit()
                : "-" %>
          </td>
          <td><%= uneCommande.getPrixtotal() %></td>
          <td><%= uneCommande.getAdresselivraison() %></td>
          <td><%= uneCommande.getIdadmin() %></td>
          <td>
            <form method="post" action="Commandes">
              <input type="hidden" name="action" value="delete">
              <input type="hidden" name="idcommande" value="<%= uneCommande.getIdcommande() %>">
              <button class="btn-delete" type="submit">Supprimer</button>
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
    