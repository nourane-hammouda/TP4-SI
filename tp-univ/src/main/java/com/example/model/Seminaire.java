package main.java.com.example.model;

public class Seminaire {
    private int seminaireId;
    private Master master;
    private String entreprise;
    private boolean confirmee;

    // Constructeurs
    public Seminaire() {}

    public Seminaire(int seminaireId, Master master, String entreprise, boolean confirmee) {
        this.seminaireId = seminaireId;
        this.master = master;
        this.entreprise = entreprise;
        this.confirmee = confirmee;
    }

    // Getters et Setters
    public int getSeminaireId() {
        return seminaireId;
    }

    public void setSeminaireId(int seminaireId) {
        this.seminaireId = seminaireId;
    }

    public Master getMaster() {
        return master;
    }

    public void setMaster(Master master) {
        this.master = master;
    }

    public String getEntreprise() {
        return entreprise;
    }

    public void setEntreprise(String entreprise) {
        this.entreprise = entreprise;
    }

    public boolean isConfirmee() {
        return confirmee;
    }

    public void setConfirmee(boolean confirmee) {
        this.confirmee = confirmee;
    }

    @Override
    public String toString() {
        return "Seminaire{" +
                "seminaireId=" + seminaireId +
                ", master=" + master +
                ", entreprise='" + entreprise + '\'' +
                ", confirmee=" + confirmee +
                '}';
    }
}
