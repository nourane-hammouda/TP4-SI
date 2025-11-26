package main.java.com.example.model;

public class Presence {
    private Seminaire seminaire;
    private Etudiant etudiant;

    // Constructeurs
    public Presence() {}

    public Presence(Seminaire seminaire, Etudiant etudiant) {
        this.seminaire = seminaire;
        this.etudiant = etudiant;
    }

    // Getters et Setters
    public Seminaire getSeminaire() {
        return seminaire;
    }

    public void setSeminaire(Seminaire seminaire) {
        this.seminaire = seminaire;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    @Override
    public String toString() {
        return "Presence{" +
                "seminaire=" + seminaire +
                ", etudiant=" + etudiant +
                '}';
    }
}
