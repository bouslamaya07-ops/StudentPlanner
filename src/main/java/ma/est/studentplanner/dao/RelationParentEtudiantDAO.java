package ma.est.studentplanner.dao;

import java.util.List;
import ma.est.studentplanner.model.RelationParentEtudiant;

public interface RelationParentEtudiantDAO {

    void ajouter(RelationParentEtudiant relation);

    RelationParentEtudiant getByEtudiant(int idEtudiant);

    List<RelationParentEtudiant> getAllByParent(int idParent);

    void supprimer(int id);
}