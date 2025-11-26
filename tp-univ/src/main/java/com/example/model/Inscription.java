package main.java.com.example.model;

public class Inscription {
    private int inscriptionId;
    private Etudiant etudiant;
    private Enseignement enseignement;

    // Constructeurs
    public Inscription() {}

    public Inscription(int inscriptionId, Etudiant etudiant, Enseignement enseignement) {
        this.inscriptionId = inscriptionId;
        this.etudiant = etudiant;
        this.enseignement = enseignement;
    }

    // Getters et Setters
    public int getInscriptionId() {
        return inscriptionId;
    }

    public void setInscriptionId(int inscriptionId) {
        this.inscriptionId = inscriptionId;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Enseignement getEnseignement() {
        return enseignement;
    }

    public void setEnseignement(Enseignement enseignement) {
        this.enseignement = enseignement;
    }

    @Override
    public String toString() {
        return "Inscription{" +
                "inscriptionId=" + inscriptionId +
                ", etudiant=" + etudiant +
                ", enseignement=" + enseignement +
                '}';
    }
}
