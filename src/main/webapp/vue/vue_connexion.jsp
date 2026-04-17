<div class="login-wrapper">
  <div class="login-card card-glass">
    <div class="login-logo">
      <img src="images/logo_4.png" alt="Logo Strikeo Tools" />
    </div>

    <h1 class="login-title">STRIKEO STOCK</h1>
    <p class="login-subtitle">Espace fournisseur</p>

    <form method="post">
      <% if (request.getAttribute("erreurConnexion") != null) { %>
        <p class="error-banner"><%= request.getAttribute("erreurConnexion") %></p>
      <% } %>
      <div class="input-group">
        <label for="identifiant">Identifiant</label>
        <input type="text" id="identifiant" name="identifiant" placeholder="Entrez votre identifiant" required />
      </div>

      <div class="input-group">
        <label for="mdp">Mot de passe</label>
        <input type="password" id="mdp" name="mdp" placeholder="Entrez votre mot de passe" required />
      </div>

      <button type="submit" name="seConnecter" class="btn-login">SE CONNECTER</button>
    </form>

    <p class="footer-text">© 2026 STRIKEO TOOLS — Tous droits réservés</p>
  </div>
</div>
