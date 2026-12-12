package ma.est.studentplanner.service.impl;

import java.util.List;

import ma.est.studentplanner.dao.MatiereDAO;
import ma.est.studentplanner.dao.impl.MatiereDAOImpl;

import ma.est.studentplanner.model.Matiere;
import ma.est.studentplanner.service.MatiereService;

public class MatiereServiceImpl implements MatiereService {

    private MatiereDAO matiereDAO;

    public MatiereServiceImpl() {
        this.matiereDAO = new MatiereDAOImpl();
    }

    @Override
    public void ajouter(Matiere matiere, int idEtudiant) {

        if (matiere.getNom() == null || matiere.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de la matière est obligatoire.");
        }

        matiere.setIdEtudiant(idEtudiant);

        matiereDAO.ajouter(matiere);
    }

    @Override
    public void modifier(Matiere matiere, int idEtudiant) {

        Matiere ancienne = matiereDAO.getById(matiere.getIdMatiere());

        if (ancienne == null || ancienne.getIdEtudiant() != idEtudiant) {
            throw new IllegalArgumentException("Matière introuvable.");
        }

        if (matiere.getNom() == null || matiere.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de la matière est obligatoire.");
        }

        matiere.setIdEtudiant(idEtudiant);

        matiereDAO.modifier(matiere);
    }

    @Override
    public void supprimer(int idMatiere, int idEtudiant) {

        Matiere matiere = matiereDAO.getById(idMatiere);

        if (matiere == null || matiere.getIdEtudiant() != idEtudiant) {
            throw new IllegalArgumentException("Matière introuvable.");
        }

        matiereDAO.supprimer(idMatiere);
    }

    @Override
    public Matiere getById(int idMatiere, int idEtudiant) {

        Matiere matiere = matiereDAO.getById(idMatiere);

        if (matiere == null || matiere.getIdEtudiant() != idEtudiant) {
            return null;
        }

        return matiere;
    }

    @Override
    public List<Matiere> getAllByEtudiant(int idEtudiant) {

        return matiereDAO.getAllByEtudiant(idEtudiant);
    }
}