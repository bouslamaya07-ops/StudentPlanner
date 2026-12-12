package ma.est.studentplanner.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.est.studentplanner.model.Utilisateur;
import ma.est.studentplanner.service.UtilisateurService;
import ma.est.studentplanner.service.impl.UtilisateurServiceImpl;

@WebServlet("/inscription")
public class InscriptionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UtilisateurService utilisateurService;

    @Override
    public void init() throws ServletException {
        utilisateurService = new UtilisateurServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/vues/inscription.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");
        String role = request.getParameter("role");
        String codeLiaison = request.getParameter("codeLiaison");

        Utilisateur utilisateur = new Utilisateur();

        utilisateur.setNom(nom);
        utilisateur.setPrenom(prenom);
        utilisateur.setEmail(email);
        utilisateur.setMotDePasse(motDePasse);

        try {

            if ("ETUDIANT".equals(role)) {

                utilisateurService.inscrireEtudiant(utilisateur);

                // Afficher le code de liaison
                request.setAttribute(
                        "codeLiaison",
                        utilisateur.getCodeLiaison()
                );

                request.getRequestDispatcher(
                        "/WEB-INF/vues/code-liaison.jsp"
                ).forward(request, response);

            } else if ("PARENT".equals(role)) {

                utilisateurService.inscrireParent(
                        utilisateur, codeLiaison);

                response.sendRedirect(
                        request.getContextPath()
                        + "/connexion?inscription=success"
                );

            } else {

                throw new IllegalArgumentException(
                        "Type de compte invalide.");
            }

        } catch (IllegalArgumentException e) {

            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("nom", nom);
            request.setAttribute("prenom", prenom);
            request.setAttribute("email", email);
            request.setAttribute("role", role);

            request.getRequestDispatcher(
                    "/WEB-INF/vues/inscription.jsp"
            ).forward(request, response);

        } catch (Exception e) {

            getServletContext().log("Erreur inscription", e);

            request.setAttribute("erreur",
                    "Une erreur est survenue pendant l'inscription.");

            request.getRequestDispatcher(
                    "/WEB-INF/vues/inscription.jsp"
            ).forward(request, response);
        }
    }
}