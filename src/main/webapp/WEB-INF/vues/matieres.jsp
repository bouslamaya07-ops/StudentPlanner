<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestion des matières</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: #f4f4f4;
        margin: 0;
        padding: 25px;
    }

    .container {
        width: 85%;
        margin: auto;
    }

    .card {
        background: white;
        padding: 20px;
        margin-bottom: 25px;
        border-radius: 8px;
    }

    input, textarea {
        width: 100%;
        padding: 10px;
        margin: 8px 0 15px;
        box-sizing: border-box;
    }

    button {
        padding: 10px 18px;
        border: none;
        cursor: pointer;
        border-radius: 5px;
    }

    .ajouter {
        background: #333;
        color: white;
    }

    .modifier {
        background: #777;
        color: white;
    }

    .supprimer {
        background: #b33;
        color: white;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        background: white;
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

    .erreur {
        color: red;
    }
</style>
</head>

<body>

<div class="container">

    <h1>Gestion des matières</h1>

    <p>
        <a href="${pageContext.request.contextPath}/dashboard">
            Retour au tableau de bord
        </a>
    </p>

    <c:if test="${not empty erreur}">
        <p class="erreur">${erreur}</p>
    </c:if>

    <!-- AJOUTER UNE MATIERE -->

    <div class="card">

        <h2>Ajouter une matière</h2>

        <form action="${pageContext.request.contextPath}/matieres"
              method="post">

            <input type="hidden" name="action" value="ajouter">

            <label>Nom de la matière :</label>

            <input type="text"
                   name="nom"
                   required>

            <label>Description :</label>

            <textarea name="description"></textarea>

            <button type="submit" class="ajouter">
                Ajouter
            </button>

        </form>

    </div>


    <!-- LISTE DES MATIERES -->

    <div class="card">

        <h2>Mes matières</h2>

        <c:choose>

            <c:when test="${empty matieres}">
                <p>Aucune matière enregistrée.</p>
            </c:when>

            <c:otherwise>

                <table>

                    <tr>
                        <th>Nom</th>
                        <th>Description</th>
                        <th>Actions</th>
                    </tr>

                    <c:forEach var="m" items="${matieres}">

                        <tr>

                            <td>${m.nom}</td>

                            <td>${m.description}</td>

                            <td>

                                <details>

                                    <summary>Modifier</summary>

                                    <form action="${pageContext.request.contextPath}/matieres"
                                          method="post">

                                        <input type="hidden"
                                               name="action"
                                               value="modifier">

                                        <input type="hidden"
                                               name="idMatiere"
                                               value="${m.idMatiere}">

                                        <label>Nom :</label>

                                        <input type="text"
                                               name="nom"
                                               value="${m.nom}"
                                               required>

                                        <label>Description :</label>

                                        <textarea name="description">${m.description}</textarea>

                                        <button type="submit" class="modifier">
                                            Enregistrer
                                        </button>

                                    </form>

                                </details>

                                <br>

                                <form action="${pageContext.request.contextPath}/matieres"
                                      method="post">

                                    <input type="hidden"
                                           name="action"
                                           value="supprimer">

                                    <input type="hidden"
                                           name="idMatiere"
                                           value="${m.idMatiere}">

                                    <button type="submit"
                                            class="supprimer"
                                            onclick="return confirm('Voulez-vous supprimer cette matière ?');">
                                        Supprimer
                                    </button>

                                </form>

                            </td>

                        </tr>

                    </c:forEach>

                </table>

            </c:otherwise>

        </c:choose>

    </div>

</div>

</body>
</html>