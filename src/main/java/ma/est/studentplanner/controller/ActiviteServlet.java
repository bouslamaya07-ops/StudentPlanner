package ma.est.studentplanner.controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.est.studentplanner.model.Activite;
import ma.est.studentplanner.model.Matiere;
import ma.est.studentplanner.service.ActiviteService;
import ma.est.studentplanner.service.MatiereService;
import ma.est.studentplanner.service.impl.ActiviteServiceImpl;
import ma.est.studentplanner.service.impl.MatiereServiceImpl;

@WebServlet("/activites")
public class ActiviteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ActiviteService activiteService;
    private MatiereService matiereService;

    @Override
    public void init() throws ServletException {
        activiteService = new ActiviteServiceImpl();
        matiereService = new MatiereServiceImpl();
    }

    // AFFICHER LES ACTIVITES
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("idUtilisateur") == null) {
            response.sendRedirect(request.getContextPath() + "/connexion");
            return;
        }

        String role = (String) session.getAttribute("role");

        if (!"ETUDIANT".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }

        int idEtudiant = (Integer) session.getAttribute("idUtilisateur");

        String titre = request.getParameter("titre");
        String type = request.getParameter("type");

        if (titre == null) {
            titre = "";
        }

        if (type == null) {
            type = "";
        }

        List<Activite> activites =
                activiteService.rechercher(idEtudiant, titre, type);

        request.setAttribute("titreRecherche", titre);
        request.setAttribute("typeRecherche", type);

        List<Matiere> matieres =
                matiereService.getAllByEtudiant(idEtudiant);

        request.setAttribute("activites", activites);
        request.setAttribute("matieres", matieres);

        request.getRequestDispatcher("/WEB-INF/vues/activites.jsp")
               .forward(request, response);
    }

    // AJOUTER / MODIFIER / SUPPRIMER
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("idUtilisateur") == null) {
            response.sendRedirect(request.getContextPath() + "/connexion");
            return;
        }

        String role = (String) session.getAttribute("role");

        if (!"ETUDIANT".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }

        int idEtudiant = (Integer) session.getAttribute("idUtilisateur");
        String action = request.getParameter("action");

        try {

            if ("ajouter".equals(action) || "modifier".equals(action)) {

                Activite activite = new Activite();

                activite.setTitre(request.getParameter("titre"));
                activite.setDescription(request.getParameter("description"));
                activite.setType(request.getParameter("type"));

                String date = request.getParameter("dateLimite");

                if (date == null || date.trim().isEmpty()) {
                    activite.setDateLimite(null);
                } else {
                    activite.setDateLimite(Date.valueOf(date));
                }

                activite.setPriorite(request.getParameter("priorite"));
                activite.setStatut(request.getParameter("statut"));

                String idMatiereParam = request.getParameter("idMatiere");

                int idMatiere = 0;

                if (idMatiereParam != null && !idMatiereParam.isEmpty()) {
                    idMatiere = Integer.parseInt(idMatiereParam);
                }

                activite.setIdMatiere(idMatiere);

                if ("ajouter".equals(action)) {

                    activiteService.ajouter(activite, idEtudiant);

                } else {

                    int idActivite = Integer.parseInt(
                            request.getParameter("idActivite")
                    );

                    activite.setIdActivite(idActivite);

                    activiteService.modifier(activite, idEtudiant);
                }

            } else if ("supprimer".equals(action)) {

                int idActivite = Integer.parseInt(
                        request.getParameter("idActivite")
                );

                activiteService.supprimer(idActivite, idEtudiant);

            } else {
                throw new IllegalArgumentException("Action invalide.");
            }

            response.sendRedirect(request.getContextPath() + "/activites");

        } catch (IllegalArgumentException e) {

            request.setAttribute("erreur", e.getMessage());

            rechargerDonnees(request, idEtudiant);

            request.getRequestDispatcher("/WEB-INF/vues/activites.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            getServletContext().log("Erreur dans ActiviteServlet", e);

            request.setAttribute("erreur",
                    "Une erreur technique est survenue. Veuillez réessayer.");

            rechargerDonnees(request, idEtudiant);

            request.getRequestDispatcher("/WEB-INF/vues/activites.jsp")
                   .forward(request, response);
        }
    }
    private void rechargerDonnees(HttpServletRequest request, int idEtudiant) {

        request.setAttribute("activites",
                activiteService.getAllByEtudiant(idEtudiant));

        request.setAttribute("matieres",
                matiereService.getAllByEtudiant(idEtudiant));
    }
}