package ma.est.studentplanner.service;

import java.util.List;
import ma.est.studentplanner.model.Activite;

public interface ActiviteService {

    void ajouter(Activite activite, int idEtudiant);

    void modifier(Activite activite, int idEtudiant);

    void supprimer(int idActivite, int idEtudiant);

    Activite getById(int idActivite, int idEtudiant);

    List<Activite> getAllByEtudiant(int idEtudiant);

    List<Activite> rechercher(int idEtudiant, String titre, String type);
}