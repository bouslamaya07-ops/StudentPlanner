package ma.est.studentplanner.service;

import java.util.List;
import ma.est.studentplanner.model.Matiere;

public interface MatiereService {

    void ajouter(Matiere matiere, int idEtudiant);

    void modifier(Matiere matiere, int idEtudiant);

    void supprimer(int idMatiere, int idEtudiant);

    Matiere getById(int idMatiere, int idEtudiant);

    List<Matiere> getAllByEtudiant(int idEtudiant);
}