package ma.est.studentplanner.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.est.studentplanner.model.Utilisateur;
import ma.est.studentplanner.service.UtilisateurService;
import ma.est.studentplanner.service.impl.UtilisateurServiceImpl;

@WebServlet("/connexion")
public class ConnexionServlet extends HttpServlet {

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

        request.getRequestDispatcher("/WEB-INF/vues/connexion.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");

        try {

            Utilisateur utilisateur =
                    utilisateurService.connecter(email, motDePasse);

            if (utilisateur == null) {

                request.setAttribute("erreur",
                        "Email ou mot de passe incorrect.");

                request.getRequestDispatcher("/WEB-INF/vues/connexion.jsp")
                       .forward(request, response);

                return;
            }

            HttpSession ancienneSession = request.getSession(false);

            if (ancienneSession != null) {
                ancienneSession.invalidate();
            }

            HttpSession session = request.getSession(true);
            
            session.setAttribute("utilisateur", utilisateur);
            session.setAttribute("idUtilisateur",
                    utilisateur.getIdUtilisateur());

            session.setAttribute("role", utilisateur.getRole());

            response.sendRedirect(
                    request.getContextPath() + "/dashboard");

        } catch (Exception e) {

            getServletContext().log("Erreur de connexion", e);

            request.setAttribute("erreur",
                    "Une erreur est survenue. Réessayez.");

            request.getRequestDispatcher("/WEB-INF/vues/connexion.jsp")
                   .forward(request, response);
        }
    }
}