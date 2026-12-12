package ma.est.studentplanner.controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.est.studentplanner.model.Matiere;
import ma.est.studentplanner.model.Utilisateur;

import ma.est.studentplanner.service.MatiereService;
import ma.est.studentplanner.service.impl.MatiereServiceImpl;

@WebServlet("/matieres")
public class MatiereServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MatiereService matiereService;

    @Override
    public void init() throws ServletException {
        matiereService = new MatiereServiceImpl();
    }

    // Afficher les matières
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect(request.getContextPath() + "/connexion");
            return;
        }

        Utilisateur utilisateur =
                (Utilisateur) session.getAttribute("utilisateur");

        if (!"ETUDIANT".equals(utilisateur.getRole())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        List<Matiere> matieres = matiereService.getAllByEtudiant(
                utilisateur.getIdUtilisateur());

        request.setAttribute("matieres", matieres);

        request.getRequestDispatcher("/WEB-INF/vues/matieres.jsp")
               .forward(request, response);
    }

    // Ajouter, modifier ou supprimer
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect(request.getContextPath() + "/connexion");
            return;
        }

        Utilisateur utilisateur =
                (Utilisateur) session.getAttribute("utilisateur");

        if (!"ETUDIANT".equals(utilisateur.getRole())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        int idEtudiant = utilisateur.getIdUtilisateur();

        String action = request.getParameter("action");

        try {

            if ("ajouter".equals(action)) {

                Matiere matiere = new Matiere();

                matiere.setNom(request.getParameter("nom"));
                matiere.setDescription(request.getParameter("description"));

                matiereService.ajouter(matiere, idEtudiant);

            } else if ("modifier".equals(action)) {

                Matiere matiere = new Matiere();

                matiere.setIdMatiere(
                        Integer.parseInt(request.getParameter("idMatiere")));

                matiere.setNom(request.getParameter("nom"));
                matiere.setDescription(request.getParameter("description"));

                matiereService.modifier(matiere, idEtudiant);

            } else if ("supprimer".equals(action)) {

                int idMatiere = Integer.parseInt(
                        request.getParameter("idMatiere"));

                matiereService.supprimer(idMatiere, idEtudiant);

            } else {

                throw new IllegalArgumentException("Action invalide.");
            }

            response.sendRedirect(request.getContextPath() + "/matieres");

        } catch (Exception e) {

            getServletContext().log("Erreur gestion matières", e);

            request.setAttribute("erreur",
                    "Une erreur est survenue pendant l'opération.");

            request.setAttribute("matieres",
                    matiereService.getAllByEtudiant(idEtudiant));

            request.getRequestDispatcher("/WEB-INF/vues/matieres.jsp")
                   .forward(request, response);
        }
    }
}