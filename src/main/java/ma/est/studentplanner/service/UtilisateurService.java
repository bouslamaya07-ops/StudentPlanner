package ma.est.studentplanner.service;

import ma.est.studentplanner.model.Utilisateur;

public interface UtilisateurService {

    void inscrireEtudiant(Utilisateur utilisateur);

    void inscrireParent(Utilisateur utilisateur, String codeLiaison);

    Utilisateur connecter(String email, String motDePasse);

    Utilisateur getById(int id);
}