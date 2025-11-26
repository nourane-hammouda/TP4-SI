package main.java.com.example.model;

public class Candidature {
    private Etudiant etudiant;
    private Master master;
    private int preference;
    private boolean confirmee;

    // Constructeurs
    public Candidature() {}

    public Candidature(Etudiant etudiant, Master master, int preference, boolean confirmee) {
        this.etudiant = etudiant;
        this.master = master;
        this.preference = preference;
        this.confirmee = confirmee;
    }

    // Getters et Setters
    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Master getMaster() {
        return master;
    }

    public void setMaster(Master master) {
        this.master = master;
    }

    public int getPreference() {
        return preference;
    }

    public void setPreference(int preference) {
        this.preference = preference;
    }

    public boolean isConfirmee() {
        return confirmee;
    }

    public void setConfirmee(boolean confirmee) {
        this.confirmee = confirmee;
    }

    @Override
    public String toString() {
        return "Candidature{" +
                "etudiant=" + etudiant +
                ", master=" + master +
                ", preference=" + preference +
                ", confirmee=" + confirmee +
                '}';
    }
}
