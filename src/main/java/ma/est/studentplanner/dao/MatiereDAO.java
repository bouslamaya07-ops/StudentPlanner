package ma.est.studentplanner.dao;

import java.util.List;
import ma.est.studentplanner.model.Matiere;

public interface MatiereDAO {

    void ajouter(Matiere matiere);

    void modifier(Matiere matiere);

    void supprimer(int id);

    Matiere getById(int id);

    List<Matiere> getAllByEtudiant(int idEtudiant);
}