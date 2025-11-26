package main.java.com.example.model;

public class Biblio {
    private int biblioId;
    private Enseignement enseignement;
    private String isbnLivre;

    // Constructeurs
    public Biblio() {}

    public Biblio(int biblioId, Enseignement enseignement, String isbnLivre) {
        this.biblioId = biblioId;
        this.enseignement = enseignement;
        this.isbnLivre = isbnLivre;
    }

    // Getters et Setters
    public int getBiblioId() {
        return biblioId;
    }

    public void setBiblioId(int biblioId) {
        this.biblioId = biblioId;
    }

    public Enseignement getEnseignement() {
        return enseignement;
    }

    public void setEnseignement(Enseignement enseignement) {
        this.enseignement = enseignement;
    }

    public String getIsbnLivre() {
        return isbnLivre;
    }

    public void setIsbnLivre(String isbnLivre) {
        this.isbnLivre = isbnLivre;
    }

    @Override
    public String toString() {
        return "Biblio{" +
                "biblioId=" + biblioId +
                ", enseignement=" + enseignement +
                ", isbnLivre='" + isbnLivre + '\'' +
                '}';
    }
}
