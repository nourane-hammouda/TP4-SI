package main.java.com.example.model ;

public class Affectation {
    private int affectationId;
    private Salle salle;
    private Master master;

    // Constructeurs
    public Affectation() {}

    public Affectation(int affectationId, Salle salle, Master master) {
        this.affectationId = affectationId;
        this.salle = salle;
        this.master = master;
    }

    // Getters et Setters
    public int getAffectationId() {
        return affectationId;
    }

    public void setAffectationId(int affectationId) {
        this.affectationId = affectationId;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    public Master getMaster() {
        return master;
    }

    public void setMaster(Master master) {
        this.master = master;
    }

    @Override
    public String toString() {
        return "Affectation{" +
                "affectationId=" + affectationId +
                ", salle=" + salle +
                ", master=" + master +
                '}';
    }
}
