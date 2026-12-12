<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestion des activités</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: #f4f4f4;
        margin: 0;
        padding: 25px;
    }

    .container {
        width: 90%;
        margin: auto;
    }

    h1, h2 {
        color: #333;
    }

    .card {
        background: white;
        padding: 20px;
        margin-bottom: 25px;
        border-radius: 8px;
    }

    input, select, textarea {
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
        margin-bottom: 15px;
    }
</style>
</head>

<body>

<div class="container">

    <h1>Gestion des activités</h1>

    <p>
        <a href="${pageContext.request.contextPath}/dashboard">
            Retour au tableau de bord
        </a>
    </p>

    <c:if test="${not empty erreur}">
        <p class="erreur">${erreur}</p>
    </c:if>

    <!-- FORMULAIRE D'AJOUT -->

    <div class="card">

        <h2>Ajouter une activité</h2>

        <form action="${pageContext.request.contextPath}/activites"
              method="post">

            <input type="hidden" name="action" value="ajouter">

            <label>Titre :</label>
            <input type="text" name="titre" required>

            <label>Description :</label>
            <textarea name="description"></textarea>

            <label>Type :</label>
            <select name="type" required>
                <option value="DEVOIR">Devoir</option>
                <option value="TACHE">Tâche</option>
                <option value="EXAMEN">Examen</option>
            </select>

            <label>Date limite :</label>
            <input type="date" name="dateLimite" required>

            <label>Priorité :</label>
            <select name="priorite">
                <option value="FAIBLE">Faible</option>
                <option value="MOYENNE" selected>Moyenne</option>
                <option value="HAUTE">Haute</option>
            </select>

            <label>Statut :</label>
            <select name="statut">
                <option value="A_FAIRE">À faire</option>
                <option value="EN_COURS">En cours</option>
                <option value="TERMINEE">Terminée</option>
            </select>

            <label>Matière :</label>
            <select name="idMatiere" required>

                <c:forEach var="m" items="${matieres}">
                    <option value="${m.idMatiere}">
                        ${m.nom}
                    </option>
                </c:forEach>

            </select>

            <button type="submit" class="ajouter">
                Ajouter
            </button>

        </form>

    </div>


    <!-- LISTE DES ACTIVITES -->

    <div class="card">

        <h2>Mes activités</h2>
        
        <h3>Rechercher une activité</h3>

<form action="${pageContext.request.contextPath}/activites" method="get">

    <input type="text"
           name="titre"
           placeholder="Rechercher par titre..."
           value="${titreRecherche}">

    <select name="type">
        <option value="">Tous les types</option>

        <option value="DEVOIR"
            ${typeRecherche == 'DEVOIR' ? 'selected' : ''}>
            Devoir
        </option>

        <option value="TACHE"
            ${typeRecherche == 'TACHE' ? 'selected' : ''}>
            Tâche
        </option>

        <option value="EXAMEN"
            ${typeRecherche == 'EXAMEN' ? 'selected' : ''}>
            Examen
        </option>
    </select>

    <button type="submit">Rechercher</button>

    <a href="${pageContext.request.contextPath}/activites">
        Réinitialiser
    </a>

</form>

        <c:choose>

            <c:when test="${empty activites}">
                <p>Aucune activité enregistrée.</p>
            </c:when>

            <c:otherwise>

                <table>

                    <tr>
                        <th>Titre</th>
                        <th>Type</th>
                        <th>Date limite</th>
                        <th>Priorité</th>
                        <th>Statut</th>
                        <th>Actions</th>
                    </tr>

                    <c:forEach var="a" items="${activites}">

                        <tr>

                            <td>${a.titre}</td>
                            <td>${a.type}</td>
                            <td>${a.dateLimite}</td>
                            <td>${a.priorite}</td>
                            <td>${a.statut}</td>

                            <td>

                                <details>
                                    <summary>Modifier</summary>

                                    <form action="${pageContext.request.contextPath}/activites"
                                          method="post">

                                        <input type="hidden"
                                               name="action"
                                               value="modifier">

                                        <input type="hidden"
                                               name="idActivite"
                                               value="${a.idActivite}">

                                        <label>Titre :</label>
                                        <input type="text"
                                               name="titre"
                                               value="${a.titre}"
                                               required>

                                        <label>Description :</label>
                                        <textarea name="description">${a.description}</textarea>

                                        <label>Type :</label>
                                        <select name="type">
                                            <option value="DEVOIR"
                                                ${a.type == 'DEVOIR' ? 'selected' : ''}>
                                                Devoir
                                            </option>

                                            <option value="TACHE"
                                                ${a.type == 'TACHE' ? 'selected' : ''}>
                                                Tâche
                                            </option>

                                            <option value="EXAMEN"
                                                ${a.type == 'EXAMEN' ? 'selected' : ''}>
                                                Examen
                                            </option>
                                        </select>

                                        <label>Date limite :</label>
                                        <input type="date"
                                               name="dateLimite"
                                               value="${a.dateLimite}"
                                               required>

                                        <label>Priorité :</label>
                                        <select name="priorite">
                                            <option value="FAIBLE"
                                                ${a.priorite == 'FAIBLE' ? 'selected' : ''}>
                                                Faible
                                            </option>

                                            <option value="MOYENNE"
                                                ${a.priorite == 'MOYENNE' ? 'selected' : ''}>
                                                Moyenne
                                            </option>

                                            <option value="HAUTE"
                                                ${a.priorite == 'HAUTE' ? 'selected' : ''}>
                                                Haute
                                            </option>
                                        </select>

                                        <label>Statut :</label>
                                        <select name="statut">
                                            <option value="A_FAIRE"
                                                ${a.statut == 'A_FAIRE' ? 'selected' : ''}>
                                                À faire
                                            </option>

                                            <option value="EN_COURS"
                                                ${a.statut == 'EN_COURS' ? 'selected' : ''}>
                                                En cours
                                            </option>

                                            <option value="TERMINEE"
                                                ${a.statut == 'TERMINEE' ? 'selected' : ''}>
                                                Terminée
                                            </option>
                                        </select>

                                        <label>Matière :</label>
                                        <select name="idMatiere">

                                            <c:forEach var="m" items="${matieres}">
                                                <option value="${m.idMatiere}"
                                                    ${a.idMatiere == m.idMatiere ? 'selected' : ''}>
                                                    ${m.nom}
                                                </option>
                                            </c:forEach>

                                        </select>

                                        <button type="submit" class="modifier">
                                            Enregistrer
                                        </button>

                                    </form>

                                </details>

                                <br>

                                <form action="${pageContext.request.contextPath}/activites"
                                      method="post">

                                    <input type="hidden"
                                           name="action"
                                           value="supprimer">

                                    <input type="hidden"
                                           name="idActivite"
                                           value="${a.idActivite}">

                                    <button type="submit"
                                            class="supprimer"
                                            onclick="return confirm('Voulez-vous supprimer cette activité ?');">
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