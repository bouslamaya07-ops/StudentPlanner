<%@ page contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Code de liaison</title>
</head>
<body>

    <h2>Inscription réussie !</h2>

    <p>Voici votre code de liaison :</p>

    <h1>${codeLiaison}</h1>

    <p>
        Conservez ce code et partagez-le avec votre parent
        pour qu'il puisse suivre votre progression.
    </p>

    <a href="${pageContext.request.contextPath}/connexion">
        Se connecter
    </a>

</body>
</html>