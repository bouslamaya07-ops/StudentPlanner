package ma.est.studentplanner.model;

import java.sql.Date;

public class Activite {

    private int idActivite;
    private String titre;
    private String description;
    private String type;
    private Date dateLimite;
    private String priorite;
    private String statut;
    private int idMatiere;
    private int idEtudiant;

    // Constructeur sans paramètres
    public Activite() {
    }

    // Constructeur avec paramètres
    public Activite(int idActivite, String titre, String description,
                    String type, Date dateLimite, String priorite,
                    String statut, int idMatiere, int idEtudiant) {

        this.idActivite = idActivite;
        this.titre = titre;
        this.description = description;
        this.type = type;
        this.dateLimite = dateLimite;
        this.priorite = priorite;
        this.statut = statut;
        this.idMatiere = idMatiere;
        this.idEtudiant = idEtudiant;
    }

    public int getIdActivite() {
        return idActivite;
    }

    public void setIdActivite(int idActivite) {
        this.idActivite = idActivite;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Date getDateLimite() {
        return dateLimite;
    }

    public void setDateLimite(Date dateLimite) {
        this.dateLimite = dateLimite;
    }

    public String getPriorite() {
        return priorite;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public int getIdMatiere() {
        return idMatiere;
    }

    public void setIdMatiere(int idMatiere) {
        this.idMatiere = idMatiere;
    }
    
    public int getIdEtudiant() {
        return idEtudiant;
    }

    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
    }
}