package ma.est.studentplanner.model;

public class Utilisateur {
	
//	les attribus
	
    private int idUtilisateur;
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    private String role;
    private String codeLiaison;
    
//	constructeur sans parametre
	
	public Utilisateur() { }
	
//	constructeur avec paramétre
	
	public Utilisateur(int idUtilisateur, String nom, String prenom, String email, String motDePasse, String role, String codeLiaison) {
		
		this.idUtilisateur = idUtilisateur;
		this.nom = nom;
		this.prenom = prenom;
		this.email = email;
		this.motDePasse = motDePasse;
		this.role = role;
		this.codeLiaison = codeLiaison;
		
		}
	
    
//    getters and setters
    
	public int getIdUtilisateur() {
		return idUtilisateur;
	}
	public void setIdUtilisateur(int idUtilisateur) {
		this.idUtilisateur = idUtilisateur;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMotDePasse() {
		return motDePasse;
	}
	public void setMotDePasse(String motDePasse) {
		this.motDePasse = motDePasse;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getCodeLiaison() {
		return codeLiaison;
	}
	public void setCodeLiaison(String codeLiaison) {
		this.codeLiaison = codeLiaison;
	}

}