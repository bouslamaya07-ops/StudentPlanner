package ma.est.studentplanner.service.impl;

import java.util.UUID;

import ma.est.studentplanner.dao.UtilisateurDAO;
import ma.est.studentplanner.dao.RelationParentEtudiantDAO;

import ma.est.studentplanner.dao.impl.UtilisateurDAOImpl;
import ma.est.studentplanner.dao.impl.RelationParentEtudiantDAOImpl;

import ma.est.studentplanner.model.Utilisateur;
import ma.est.studentplanner.model.RelationParentEtudiant;

import ma.est.studentplanner.service.UtilisateurService;
import ma.est.studentplanner.util.PasswordUtil;

public class UtilisateurServiceImpl implements UtilisateurService {

    private UtilisateurDAO utilisateurDAO;
    private RelationParentEtudiantDAO relationDAO;

    public UtilisateurServiceImpl() {
        this.utilisateurDAO = new UtilisateurDAOImpl();
        this.relationDAO = new RelationParentEtudiantDAOImpl();
    }

    @Override
    public void inscrireEtudiant(Utilisateur utilisateur) {

        verifierDonnees(utilisateur);

        if (utilisateurDAO.getByEmail(utilisateur.getEmail()) != null) {
            throw new IllegalArgumentException("Email déjà utilisé.");
        }

        utilisateur.setRole("ETUDIANT");

        String code;

        do {
            code = UUID.randomUUID().toString()
                    .substring(0, 8).toUpperCase();
        } while (utilisateurDAO.getByCodeLiaison(code) != null);

        utilisateur.setCodeLiaison(code);

        utilisateur.setMotDePasse(
                PasswordUtil.hashPassword(utilisateur.getMotDePasse()));

        utilisateurDAO.ajouter(utilisateur);
    }

    @Override
    public void inscrireParent(Utilisateur utilisateur, String codeLiaison) {

        verifierDonnees(utilisateur);

        if (utilisateurDAO.getByEmail(utilisateur.getEmail()) != null) {
            throw new IllegalArgumentException("Email déjà utilisé.");
        }

        if (codeLiaison == null || codeLiaison.trim().isEmpty()) {
            throw new IllegalArgumentException("Code de liaison obligatoire.");
        }

        Utilisateur etudiant =
                utilisateurDAO.getByCodeLiaison(codeLiaison.trim());

        if (etudiant == null || !"ETUDIANT".equals(etudiant.getRole())) {
            throw new IllegalArgumentException("Code de liaison invalide.");
        }

        if (relationDAO.getByEtudiant(etudiant.getIdUtilisateur()) != null) {
            throw new IllegalArgumentException(
                    "Cet étudiant possède déjà un parent lié.");
        }

        utilisateur.setRole("PARENT");
        utilisateur.setCodeLiaison(null);

        utilisateur.setMotDePasse(
                PasswordUtil.hashPassword(utilisateur.getMotDePasse()));

        utilisateurDAO.ajouter(utilisateur);

        Utilisateur parent =
                utilisateurDAO.getByEmail(utilisateur.getEmail());

        RelationParentEtudiant relation =
                new RelationParentEtudiant();

        relation.setIdParent(parent.getIdUtilisateur());
        relation.setIdEtudiant(etudiant.getIdUtilisateur());

        relationDAO.ajouter(relation);
    }

    @Override
    public Utilisateur connecter(String email, String motDePasse) {

        Utilisateur utilisateur = utilisateurDAO.getByEmail(email);

        if (utilisateur == null) {
            return null;
        }

        boolean valide = PasswordUtil.verifier(
                motDePasse, utilisateur.getMotDePasse());

        if (!valide) {
            return null;
        }

        return utilisateur;
    }

    @Override
    public Utilisateur getById(int id) {

        return utilisateurDAO.getById(id);
    }

    private void verifierDonnees(Utilisateur utilisateur) {

        if (utilisateur.getNom() == null
                || utilisateur.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Nom obligatoire.");
        }

        if (utilisateur.getPrenom() == null
                || utilisateur.getPrenom().trim().isEmpty()) {
            throw new IllegalArgumentException("Prénom obligatoire.");
        }

        if (utilisateur.getEmail() == null
                || !utilisateur.getEmail().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Email invalide.");
        }

        if (utilisateur.getMotDePasse() == null
                || utilisateur.getMotDePasse().length() < 8) {
            throw new IllegalArgumentException(
                    "Le mot de passe doit contenir au moins 8 caractères.");
        }
    }
}