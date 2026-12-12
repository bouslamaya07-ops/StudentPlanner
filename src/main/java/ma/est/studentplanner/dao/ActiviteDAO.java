package ma.est.studentplanner.dao;

import java.util.List;
import ma.est.studentplanner.model.Activite;

public interface ActiviteDAO {

    void ajouter(Activite activite);

    void modifier(Activite activite);

    void supprimer(int id);

    Activite getById(int id);

    List<Activite> getAll();
    
    List<Activite> rechercher(
    	    int idEtudiant,
    	    String titre,
    	    String type
    	);
}