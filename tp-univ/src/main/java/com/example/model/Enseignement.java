package main.java.com.example.model;

public class Enseignement {
    private int enseignementId;
    private Master master;
    private String intitule;
    private String description;
    private String obligatoire;
    private Enseignant enseignant;

    // Constructeurs
    public Enseignement() {}

    public Enseignement(int enseignementId, Master master, String intitule, String description, String obligatoire, Enseignant enseignant) {
        this.enseignementId = enseignementId;
        this.master = master;
        this.intitule = intitule;
        this.description = description;
        this.obligatoire = obligatoire;
        this.enseignant = enseignant;
    }

    // Getters et Setters
    public int getEnseignementId() {
        return enseignementId;
    }

    public void setEnseignementId(int enseignementId) {
        this.enseignementId = enseignementId;
    }

    public Master getMaster() {
        return master;
    }

    public void setMaster(Master master) {
        this.master = master;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getObligatoire() {
        return obligatoire;
    }

    public void setObligatoire(String obligatoire) {
        this.obligatoire = obligatoire;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    @Override
    public String toString() {
        return "Enseignement{" +
                "enseignementId=" + enseignementId +
                ", master=" + master +
                ", intitule='" + intitule + '\'' +
                ", description='" + description + '\'' +
                ", obligatoire='" + obligatoire + '\'' +
                ", enseignant=" + enseignant +
                '}';
    }
}
