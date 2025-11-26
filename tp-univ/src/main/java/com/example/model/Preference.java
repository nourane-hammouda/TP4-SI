package main.java.com.example.model;

public class Preference {
    private int preferenceId;
    private Etudiant etudiant;
    private Enseignement enseignement;
    private int preference;

    // Constructeurs
    public Preference() {}

    public Preference(int preferenceId, Etudiant etudiant, Enseignement enseignement, int preference) {
        this.preferenceId = preferenceId;
        this.etudiant = etudiant;
        this.enseignement = enseignement;
        this.preference = preference;
    }

    // Getters et Setters
    public int getPreferenceId() {
        return preferenceId;
    }

    public void setPreferenceId(int preferenceId) {
        this.preferenceId = preferenceId;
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

    public int getPreference() {
        return preference;
    }

    public void setPreference(int preference) {
        this.preference = preference;
    }

    @Override
    public String toString() {
        return "Preference{" +
                "preferenceId=" + preferenceId +
                ", etudiant=" + etudiant +
                ", enseignement=" + enseignement +
                ", preference=" + preference +
                '}';
    }
}
