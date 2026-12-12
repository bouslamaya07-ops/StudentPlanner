package ma.est.studentplanner.model;

public class Matiere {
	
	private int idMatiere;
    private String nom;
    private String description;
    private int idEtudiant;
    
    public Matiere() {
	}
    
    public Matiere(int idMatiere, String nom, String description, int idEtudiant) {
		this.idMatiere = idMatiere;
		this.nom = nom;
		this.description = description;
		this.idEtudiant = idEtudiant;
	}

	public int getIdMatiere() {
		return idMatiere;
	}

	public void setIdMatiere(int idMatiere) {
		this.idMatiere = idMatiere;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getIdEtudiant() {
		return idEtudiant;
	}

	public void setIdEtudiant(int idEtudiant) {
		this.idEtudiant = idEtudiant;
	}

}