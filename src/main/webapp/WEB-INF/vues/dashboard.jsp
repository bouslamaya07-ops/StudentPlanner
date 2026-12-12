<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard - StudentPlanner</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: #f2f2f2;
        margin: 0;
        padding: 25px;
    }

    .container {
        width: 90%;
        margin: auto;
    }

    .header {
        background: #333;
        color: white;
        padding: 20px;
        border-radius: 8px;
        display: flex;
        justify-content: space-between;
        align-items: center;
    }

    .header a {
        color: white;
    }

    .stats {
        display: flex;
        gap: 20px;
        margin: 25px 0;
    }

    .card {
        background: white;
        padding: 20px;
        flex: 1;
        text-align: center;
        border-radius: 8px;
    }

    .card h2 {
        font-size: 30px;
        color: #333;
    }

    .menu {
        display: flex;
        gap: 15px;
        margin-top: 25px;
    }

    .menu a {
        background: #444;
        color: white;
        padding: 15px;
        text-decoration: none;
        border-radius: 5px;
    }

    .section {
        background: white;
        padding: 20px;
        margin-top: 25px;
        border-radius: 8px;
    }

    table {
        width: 100%;
        border-collapse: collapse;
    }

    th, td {
        padding: 12px;
        border: 1px solid #ddd;
        text-align: left;
    }

    th {
        background: #333;
        color: white;
    }
</style>

</head>

<body>

<div class="container">

    <!-- HEADER -->

    <div class="header">

        <div>
            <h1>StudentPlanner</h1>

            <p>
                Bienvenue
                ${sessionScope.utilisateur.prenom}
                ${sessionScope.utilisateur.nom}
            </p>

            <p>Rôle : ${sessionScope.role}</p>
        </div>

        <form action="${pageContext.request.contextPath}/deconnexion" method="post">
    <button type="submit">Déconnexion</button>
</form>

    </div>


    <!-- STATISTIQUES -->

    <h2>Mon tableau de bord</h2>

    <div class="stats">

        <div class="card">
            <h3>Total activités</h3>
            <h2>${total}</h2>
        </div>

        <div class="card">
            <h3>Terminées</h3>
            <h2>${terminees}</h2>
        </div>

        <div class="card">
            <h3>En cours</h3>
            <h2>${enCours}</h2>
        </div>

        <div class="card">
            <h3>À faire</h3>
            <h2>${aFaire}</h2>
        </div>

    </div>


    <!-- MENU ETUDIANT -->

    <c:if test="${sessionScope.role == 'ETUDIANT'}">

        <div class="menu">

            <a href="${pageContext.request.contextPath}/matieres">
                Gestion des matières
            </a>

            <a href="${pageContext.request.contextPath}/activites">
                Gestion des activités
            </a>

        </div>

    </c:if>


    <!-- ESPACE PARENT -->

    <c:if test="${sessionScope.role == 'PARENT'}">

        <div class="section">

            <h2>Mes étudiants suivis</h2>

            <c:choose>

                <c:when test="${empty etudiants}">
                    <p>Aucun étudiant lié à votre compte.</p>
                </c:when>

                <c:otherwise>

                    <table>

                        <tr>
                            <th>Nom</th>
                            <th>Prénom</th>
                            <th>Email</th>
                        </tr>

                        <c:forEach var="e" items="${etudiants}">

                            <tr>
                                <td>${e.nom}</td>
                                <td>${e.prenom}</td>
                                <td>${e.email}</td>
                            </tr>

                        </c:forEach>

                    </table>

                </c:otherwise>

            </c:choose>

        </div>

    </c:if>

</div>

</body>
</html>