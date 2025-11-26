package main.java.com.example.model;

public class Stage {
    private int stageId;
    private Etudiant etudiant;
    private String descriptif;
    private String entreprise;

    // Constructeurs
    public Stage() {}

    public Stage(int stageId, Etudiant etudiant, String descriptif, String entreprise) {
        this.stageId = stageId;
        this.etudiant = etudiant;
        this.descriptif = descriptif;
        this.entreprise = entreprise;
    }

    // Getters et Setters
    public int getStageId() {
        return stageId;
    }

    public void setStageId(int stageId) {
        this.stageId = stageId;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public String getDescriptif() {
        return descriptif;
    }

    public void setDescriptif(String descriptif) {
        this.descriptif = descriptif;
    }

    public String getEntreprise() {
        return entreprise;
    }

    public void setEntreprise(String entreprise) {
        this.entreprise = entreprise;
    }

    @Override
    public String toString() {
        return "Stage{" +
                "stageId=" + stageId +
                ", etudiant=" + etudiant +
                ", descriptif='" + descriptif + '\'' +
                ", entreprise='" + entreprise + '\'' +
                '}';
    }
}
