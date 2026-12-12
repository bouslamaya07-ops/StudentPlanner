<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Erreur serveur</title>
<style>
body {
    font-family: Arial;
    text-align: center;
    background: #f4f4f4;
    padding: 100px 20px;
}
h1 { font-size: 70px; color: #444; }
p { color: #666; }
a {
    display: inline-block;
    padding: 12px 25px;
    background: #333;
    color: white;
    text-decoration: none;
    border-radius: 6px;
}
</style>
</head>
<body>
    <h1>500</h1>
    <h2>Erreur interne du serveur</h2>
    <p>Une erreur inattendue est survenue. Veuillez réessayer plus tard.</p>
    <a href="<%= request.getContextPath() %>/connexion">Retour à l'accueil</a>
</body>
</html>