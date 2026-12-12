package ma.est.studentplanner.service.impl;

import java.util.ArrayList;
import java.util.List;

import ma.est.studentplanner.dao.RelationParentEtudiantDAO;
import ma.est.studentplanner.dao.UtilisateurDAO;

import ma.est.studentplanner.dao.impl.RelationParentEtudiantDAOImpl;
import ma.est.studentplanner.dao.impl.UtilisateurDAOImpl;

import ma.est.studentplanner.model.RelationParentEtudiant;
import ma.est.studentplanner.model.Utilisateur;

import ma.est.studentplanner.service.RelationParentEtudiantService;

public class RelationParentEtudiantServiceImpl
        implements RelationParentEtudiantService {

    private RelationParentEtudiantDAO relationDAO;
    private UtilisateurDAO utilisateurDAO;

    public RelationParentEtudiantServiceImpl() {

        this.relationDAO = new RelationParentEtudiantDAOImpl();
        this.utilisateurDAO = new UtilisateurDAOImpl();
    }

    @Override
    public void lierParentEtudiant(int idParent, String codeLiaison) {

        Utilisateur parent = utilisateurDAO.getById(idParent);

        if (parent == null || !"PARENT".equals(parent.getRole())) {
            throw new IllegalArgumentException("Compte parent invalide.");
        }

        Utilisateur etudiant =
                utilisateurDAO.getByCodeLiaison(codeLiaison);

        if (etudiant == null || !"ETUDIANT".equals(etudiant.getRole())) {
            throw new IllegalArgumentException("Code de liaison invalide.");
        }

        if (relationDAO.getByEtudiant(etudiant.getIdUtilisateur()) != null) {
            throw new IllegalArgumentException(
                    "Cet étudiant possède déjà un parent.");
        }

        RelationParentEtudiant relation =
                new RelationParentEtudiant();

        relation.setIdParent(idParent);
        relation.setIdEtudiant(etudiant.getIdUtilisateur());

        relationDAO.ajouter(relation);
    }

    @Override
    public RelationParentEtudiant getByEtudiant(int idEtudiant) {

        return relationDAO.getByEtudiant(idEtudiant);
    }

    @Override
    public List<RelationParentEtudiant> getAllByParent(int idParent) {

        return relationDAO.getAllByParent(idParent);
    }
}