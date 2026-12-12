<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Connexion - StudentPlanner</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: #eeeeee;
        margin: 0;
        padding: 0;
    }

    .container {
        width: 350px;
        margin: 100px auto;
        background: white;
        padding: 30px;
        border-radius: 10px;
    }

    h1 {
        text-align: center;
        color: #333;
    }

    input {
        width: 100%;
        padding: 12px;
        margin: 10px 0 20px;
        box-sizing: border-box;
    }

    button {
        width: 100%;
        padding: 12px;
        background: #333;
        color: white;
        border: none;
        cursor: pointer;
    }

    .erreur {
        color: red;
        text-align: center;
    }

    .success {
        color: green;
        text-align: center;
    }

    p {
        text-align: center;
    }
</style>

</head>

<body>

<div class="container">

    <h1>StudentPlanner</h1>

    <h3>Connexion</h3>

    <% if (request.getAttribute("erreur") != null) { %>
        <p class="erreur">
            <%= request.getAttribute("erreur") %>
        </p>
    <% } %>

    <% if ("success".equals(request.getParameter("inscription"))) { %>
        <p class="success">
            Inscription réussie ! Connectez-vous.
        </p>
    <% } %>

    <form action="${pageContext.request.contextPath}/connexion"
          method="post">

        <label>Email :</label>

        <input type="email"
               name="email"
               required>

        <label>Mot de passe :</label>

        <input type="password"
               name="motDePasse"
               required>

        <button type="submit">
            Se connecter
        </button>

    </form>

    <p>
        Vous n'avez pas de compte ?
        <a href="${pageContext.request.contextPath}/inscription">
            S'inscrire
        </a>
    </p>

</div>

</body>
</html>