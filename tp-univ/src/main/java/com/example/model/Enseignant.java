package main.java.com.example.model;

public class Enseignant {
    private int enseignantId;
    private Departement departement;
    private String nom;
    private String prenom;
    private String grade;
    private String telephone;
    private String fax;
    private String email;

    // Constructeurs
    public Enseignant() {}

    public Enseignant(int enseignantId, Departement departement, String nom, String prenom, String grade, String telephone, String fax, String email) {
        this.enseignantId = enseignantId;
        this.departement = departement;
        this.nom = nom;
        this.prenom = prenom;
        this.grade = grade;
        this.telephone = telephone;
        this.fax = fax;
        this.email = email;
    }

    // Getters et Setters
    public int getEnseignantId() {
        return enseignantId;
    }

    public void setEnseignantId(int enseignantId) {
        this.enseignantId = enseignantId;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Enseignant{" +
                "enseignantId=" + enseignantId +
                ", departement=" + departement +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", grade='" + grade + '\'' +
                ", telephone='" + telephone + '\'' +
                ", fax='" + fax + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
