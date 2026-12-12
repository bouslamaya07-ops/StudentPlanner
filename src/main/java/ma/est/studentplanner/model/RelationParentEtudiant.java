package ma.est.studentplanner.model;

public class RelationParentEtudiant {

    private int idRelation;
    private int idParent;
    private int idEtudiant;

    // Constructeur sans paramètres
    public RelationParentEtudiant() {
    }

    // Constructeur avec paramètres
    public RelationParentEtudiant(int idRelation, int idParent, int idEtudiant) {
        this.idRelation = idRelation;
        this.idParent = idParent;
        this.idEtudiant = idEtudiant;
    }

    public int getIdRelation() {
        return idRelation;
    }

    public void setIdRelation(int idRelation) {
        this.idRelation = idRelation;
    }

    public int getIdParent() {
        return idParent;
    }

    public void setIdParent(int idParent) {
        this.idParent = idParent;
    }

    public int getIdEtudiant() {
        return idEtudiant;
    }

    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
    }
}