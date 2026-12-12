package ma.est.studentplanner.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.est.studentplanner.model.Activite;
import ma.est.studentplanner.model.Utilisateur;
import ma.est.studentplanner.model.RelationParentEtudiant;

import ma.est.studentplanner.service.ActiviteService;
import ma.est.studentplanner.service.UtilisateurService;
import ma.est.studentplanner.service.RelationParentEtudiantService;

import ma.est.studentplanner.service.impl.ActiviteServiceImpl;
import ma.est.studentplanner.service.impl.UtilisateurServiceImpl;
import ma.est.studentplanner.service.impl.RelationParentEtudiantServiceImpl;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ActiviteService activiteService;
    private UtilisateurService utilisateurService;
    private RelationParentEtudiantService relationService;

    @Override
    public void init() throws ServletException {

        activiteService = new ActiviteServiceImpl();
        utilisateurService = new UtilisateurServiceImpl();
        relationService = new RelationParentEtudiantServiceImpl();
    }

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

        List<Activite> activites = new ArrayList<>();

        if ("ETUDIANT".equals(utilisateur.getRole())) {

            activites = activiteService.getAllByEtudiant(
                    utilisateur.getIdUtilisateur());

        } else if ("PARENT".equals(utilisateur.getRole())) {

            List<RelationParentEtudiant> relations =
                    relationService.getAllByParent(
                            utilisateur.getIdUtilisateur());

            List<Utilisateur> etudiants = new ArrayList<>();

            for (RelationParentEtudiant relation : relations) {

                Utilisateur etudiant = utilisateurService.getById(
                        relation.getIdEtudiant());

                if (etudiant != null) {

                    etudiants.add(etudiant);

                    activites.addAll(
                            activiteService.getAllByEtudiant(
                                    etudiant.getIdUtilisateur()));
                }
            }

            request.setAttribute("etudiants", etudiants);

        } else {

            session.invalidate();
            response.sendRedirect(request.getContextPath() + "/connexion");
            return;
        }

        int total = activites.size();
        int terminees = 0;
        int enCours = 0;
        int aFaire = 0;

        for (Activite activite : activites) {

            if ("TERMINEE".equals(activite.getStatut())) {
                terminees++;

            } else if ("EN_COURS".equals(activite.getStatut())) {
                enCours++;

            } else if ("A_FAIRE".equals(activite.getStatut())) {
                aFaire++;
            }
        }

        request.setAttribute("activites", activites);
        request.setAttribute("total", total);
        request.setAttribute("terminees", terminees);
        request.setAttribute("enCours", enCours);
        request.setAttribute("aFaire", aFaire);

        request.getRequestDispatcher("/WEB-INF/vues/dashboard.jsp")
                .forward(request, response);
    }
}