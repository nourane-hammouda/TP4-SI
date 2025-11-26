package main.java.com.example.model;

public class Departement {
    private int departementId;
    private String nomDepartement;

    // Constructeurs
    public Departement() {}

    public Departement(int departementId, String nomDepartement) {
        this.departementId = departementId;
        this.nomDepartement = nomDepartement;
    }

    // Getters et Setters
    public int getDepartementId() {
        return departementId;
    }

    public void setDepartementId(int departementId) {
        this.departementId = departementId;
    }

    public String getNomDepartement() {
        return nomDepartement;
    }

    public void setNomDepartement(String nomDepartement) {
        this.nomDepartement = nomDepartement;
    }

    @Override
    public String toString() {
        return "Departement{" +
                "departementId=" + departementId +
                ", nomDepartement='" + nomDepartement + '\'' +
                '}';
    }
}
