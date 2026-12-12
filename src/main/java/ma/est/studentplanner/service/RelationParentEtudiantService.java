package ma.est.studentplanner.service;

import java.util.List;
import ma.est.studentplanner.model.RelationParentEtudiant;

public interface RelationParentEtudiantService {

    void lierParentEtudiant(int idParent, String codeLiaison);

    RelationParentEtudiant getByEtudiant(int idEtudiant);

    List<RelationParentEtudiant> getAllByParent(int idParent);
}
