package ma.est.studentplanner.service.impl;

import java.util.ArrayList;
import java.util.List;

import ma.est.studentplanner.dao.ActiviteDAO;
import ma.est.studentplanner.dao.MatiereDAO;
import ma.est.studentplanner.dao.impl.ActiviteDAOImpl;
import ma.est.studentplanner.dao.impl.MatiereDAOImpl;
import ma.est.studentplanner.model.Activite;
import ma.est.studentplanner.model.Matiere;
import ma.est.studentplanner.service.ActiviteService;

public class ActiviteServiceImpl implements ActiviteService {

    private ActiviteDAO activiteDAO;
    private MatiereDAO matiereDAO;

    public ActiviteServiceImpl() {
        this.activiteDAO = new ActiviteDAOImpl();
        this.matiereDAO = new MatiereDAOImpl();
    }

    // Validation des données
    private void validerActivite(Activite activite) {

        if (activite.getTitre() == null ||
                activite.getTitre().trim().isEmpty()) {
            throw new IllegalArgumentException("Le titre est obligatoire.");
        }

        if (activite.getDateLimite() == null) {
            throw new IllegalArgumentException("La date limite est obligatoire.");
        }

        if (!"DEVOIR".equals(activite.getType()) &&
            !"TACHE".equals(activite.getType()) &&
            !"EXAMEN".equals(activite.getType())) {
            throw new IllegalArgumentException("Type d'activité invalide.");
        }

        if (!"FAIBLE".equals(activite.getPriorite()) &&
            !"MOYENNE".equals(activite.getPriorite()) &&
            !"HAUTE".equals(activite.getPriorite())) {
            throw new IllegalArgumentException("Priorité invalide.");
        }

        if (!"A_FAIRE".equals(activite.getStatut()) &&
            !"EN_COURS".equals(activite.getStatut()) &&
            !"TERMINEE".equals(activite.getStatut())) {
            throw new IllegalArgumentException("Statut invalide.");
        }

        if (activite.getIdMatiere() <= 0) {
            throw new IllegalArgumentException("Veuillez choisir une matière.");
        }
    }

    @Override
    public void ajouter(Activite activite, int idEtudiant) {

        validerActivite(activite);

        Matiere matiere = matiereDAO.getById(activite.getIdMatiere());

        if (matiere == null || matiere.getIdEtudiant() != idEtudiant) {
            throw new IllegalArgumentException(
                    "Vous ne pouvez pas utiliser cette matière.");
        }

        activite.setTitre(activite.getTitre().trim());
        activite.setIdEtudiant(idEtudiant);

        activiteDAO.ajouter(activite);
    }

    @Override
    public void modifier(Activite activite, int idEtudiant) {

        validerActivite(activite);

        Activite ancienne = activiteDAO.getById(activite.getIdActivite());

        if (ancienne == null || ancienne.getIdEtudiant() != idEtudiant) {
            throw new IllegalArgumentException("Activité introuvable.");
        }

        Matiere matiere = matiereDAO.getById(activite.getIdMatiere());

        if (matiere == null || matiere.getIdEtudiant() != idEtudiant) {
            throw new IllegalArgumentException(
                    "Vous ne pouvez pas utiliser cette matière.");
        }

        activite.setTitre(activite.getTitre().trim());
        activite.setIdEtudiant(idEtudiant);

        activiteDAO.modifier(activite);
    }

    @Override
    public void supprimer(int idActivite, int idEtudiant) {

        Activite activite = activiteDAO.getById(idActivite);

        if (activite == null || activite.getIdEtudiant() != idEtudiant) {
            throw new IllegalArgumentException("Activité introuvable.");
        }

        activiteDAO.supprimer(idActivite);
    }

    @Override
    public Activite getById(int idActivite, int idEtudiant) {

        Activite activite = activiteDAO.getById(idActivite);

        if (activite == null || activite.getIdEtudiant() != idEtudiant) {
            return null;
        }

        return activite;
    }

    @Override
    public List<Activite> getAllByEtudiant(int idEtudiant) {

        List<Activite> toutes = activiteDAO.getAll();
        List<Activite> resultat = new ArrayList<>();

        for (Activite activite : toutes) {
            if (activite.getIdEtudiant() == idEtudiant) {
                resultat.add(activite);
            }
        }

        return resultat;
    }

    @Override
    public List<Activite> rechercher(int idEtudiant, String titre, String type) {

        if (titre == null) {
            titre = "";
        }

        if (type == null) {
            type = "";
        }

        titre = titre.trim();

        if (!type.isEmpty() &&
            !"DEVOIR".equals(type) &&
            !"TACHE".equals(type) &&
            !"EXAMEN".equals(type)) {
            throw new IllegalArgumentException("Type de recherche invalide.");
        }

        return activiteDAO.rechercher(idEtudiant, titre, type);
    }
}