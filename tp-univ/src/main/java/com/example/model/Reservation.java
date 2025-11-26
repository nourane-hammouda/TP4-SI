package main.java.com.example.model;

import java.util.Date;

public class Reservation {
    private int reservationId;
    private Salle salle;
    private Enseignement enseignement;
    private Enseignant enseignant;
    private Date dateResa;
    private String heureDebut;
    private String heureFin;
    private int nombreHeures;

    // Constructeurs
    public Reservation() {}

    public Reservation(int reservationId, Salle salle, Enseignement enseignement, Enseignant enseignant, Date dateResa, String heureDebut, String heureFin, int nombreHeures) {
        this.reservationId = reservationId;
        this.salle = salle;
        this.enseignement = enseignement;
        this.enseignant = enseignant;
        this.dateResa = dateResa;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
        this.nombreHeures = nombreHeures;
    }

    // Getters et Setters
    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    public Enseignement getEnseignement() {
        return enseignement;
    }

    public void setEnseignement(Enseignement enseignement) {
        this.enseignement = enseignement;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    public Date getDateResa() {
        return dateResa;
    }

    public void setDateResa(Date dateResa) {
        this.dateResa = dateResa;
    }

    public String getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(String heureDebut) {
        this.heureDebut = heureDebut;
    }

    public String getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(String heureFin) {
        this.heureFin = heureFin;
    }

    public int getNombreHeures() {
        return nombreHeures;
    }

    public void setNombreHeures(int nombreHeures) {
        this.nombreHeures = nombreHeures;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId=" + reservationId +
                ", salle=" + salle +
                ", enseignement=" + enseignement +
                ", enseignant=" + enseignant +
                ", dateResa=" + dateResa +
                ", heureDebut='" + heureDebut + '\'' +
                ", heureFin='" + heureFin + '\'' +
                ", nombreHeures=" + nombreHeures +
                '}';
    }
}
