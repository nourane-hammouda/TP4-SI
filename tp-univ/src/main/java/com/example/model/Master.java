package main.java.com.example.model;

public class Master {
    private int masterId;
    private String nomMaster;
    private Enseignant responsable;
    private Departement departement;

    // Constructeurs
    public Master() {}
    public Master(int masterId, String nomMaster) {
        this.masterId = masterId;
        this.nomMaster = nomMaster;
        this.responsable = null;
        this.departement = null;
    }
    public Master(int masterId, String nomMaster, Enseignant responsable, Departement departement) {
        this.masterId = masterId;
        this.nomMaster = nomMaster;
        this.responsable = responsable;
        this.departement = departement;
    }

    // Getters et Setters
    public int getMasterId() {
        return masterId;
    }

    public void setMasterId(int masterId) {
        this.masterId = masterId;
    }

    public String getNomMaster() {
        return nomMaster;
    }

    public void setNomMaster(String nomMaster) {
        this.nomMaster = nomMaster;
    }

    public Enseignant getResponsable() {
        return responsable;
    }

    public void setResponsable(Enseignant responsable) {
        this.responsable = responsable;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    @Override
    public String toString() {
        return "Master{" +
                "masterId=" + masterId +
                ", nomMaster='" + nomMaster + '\'' +
                ", responsable=" + responsable +
                ", departement=" + departement +
                '}';
    }
}
