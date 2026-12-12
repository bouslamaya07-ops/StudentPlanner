package ma.est.studentplanner.dao;

import ma.est.studentplanner.model.Utilisateur;

public interface UtilisateurDAO {

    void ajouter(Utilisateur utilisateur);

    Utilisateur getByEmail(String email);

    Utilisateur getById(int id);

    Utilisateur getByCodeLiaison(String codeLiaison);
}