package main.java.com.example.model;

public class Note {
    private int noteId;
    private Inscription inscription;
    private Float note;

    // Constructeur par défaut
    public Note() {}

    // Constructeur avec tous les champs
    public Note(int noteId, Inscription inscription, Float note) {
        this.noteId = noteId;
        this.inscription = inscription;
        this.note = note;
    }

    // Getters et Setters
    public int getNoteId() {
        return noteId;
    }

    public void setNoteId(int noteId) {
        this.noteId = noteId;
    }

    public Inscription getInscription() {
        return inscription;
    }

    public void setInscription(Inscription inscription) {
        this.inscription = inscription;
    }

    public Float getNote() {
        return note;
    }

    public void setNote(Float note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "Note{" +
                "noteId=" + noteId +
                ", inscription=" + inscription +
                ", note=" + note +
                '}';
    }
}
