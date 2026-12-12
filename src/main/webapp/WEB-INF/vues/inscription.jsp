<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Inscription - StudentPlanner</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: #eeeeee;
        margin: 0;
        padding: 0;
    }

    .container {
        width: 400px;
        margin: 50px auto;
        background: white;
        padding: 30px;
        border-radius: 10px;
    }

    h1, h3 {
        text-align: center;
        color: #333;
    }

    input, select {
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

    p {
        text-align: center;
    }

    #codeParent {
        display: none;
    }
</style>

</head>

<body>

<div class="container">

    <h1>StudentPlanner</h1>

    <h3>Créer un compte</h3>

    <% if (request.getAttribute("erreur") != null) { %>
        <p class="erreur">
            <%= request.getAttribute("erreur") %>
        </p>
    <% } %>

    <form action="${pageContext.request.contextPath}/inscription"
          method="post">

        <label>Nom :</label>

        <input type="text"
               name="nom"
               value="${nom}"
               required>

        <label>Prénom :</label>

        <input type="text"
               name="prenom"
               value="${prenom}"
               required>

        <label>Email :</label>

        <input type="email"
               name="email"
               value="${email}"
               required>

        <label>Mot de passe :</label>

        <input type="password"
               name="motDePasse"
               required
               minlength="6">

        <label>Type de compte :</label>

        <select name="role" id="role" onchange="afficherCode()" required>

            <option value="ETUDIANT"
                ${role == 'ETUDIANT' ? 'selected' : ''}>
                Étudiant
            </option>

            <option value="PARENT"
                ${role == 'PARENT' ? 'selected' : ''}>
                Parent
            </option>

        </select>

        <div id="codeParent">

            <label>Code de liaison de l'étudiant :</label>

            <input type="text"
                   name="codeLiaison"
                   id="codeLiaison"
                   placeholder="Entrez le code de l'étudiant">

        </div>

        <button type="submit">
            S'inscrire
        </button>

    </form>

    <p>
        Vous avez déjà un compte ?
        <a href="${pageContext.request.contextPath}/connexion">
            Se connecter
        </a>
    </p>

</div>

<script>

function afficherCode() {

    var role = document.getElementById("role").value;

    var codeParent = document.getElementById("codeParent");

    var champCode = document.getElementById("codeLiaison");

    if (role === "PARENT") {

        codeParent.style.display = "block";
        champCode.required = true;

    } else {

        codeParent.style.display = "none";
        champCode.required = false;

    }
}

afficherCode();

</script>

</body>
</html>