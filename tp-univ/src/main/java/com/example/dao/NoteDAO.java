package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Note;
import main.java.com.example.model.Inscription;

public class NoteDAO {
    private Connection connection;

    // Constructeur par défaut
    public NoteDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    // Constructeur avec une connexion existante
    public NoteDAO(Connection connection) {
        this.connection = connection;
    }

    // =============================================
    // CRUD Operations
    // =============================================

    /**
     * Trouver une note par son ID
     */
    public Note findById(int noteId) throws SQLException {
        String sql = "SELECT * FROM Note WHERE Note_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Note note = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, noteId);
            rs = ps.executeQuery();
            if (rs.next()) {
                note = new Note();
                note.setNoteId(rs.getInt("Note_ID"));
                // Récupérer l'inscription associée
                InscriptionDAO inscriptionDAO = new InscriptionDAO(connection);
                Inscription inscription = inscriptionDAO.findById(rs.getInt("Inscription_ID"));
                note.setInscription(inscription);
                note.setNote(rs.getFloat("Note"));
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return note;
    }

    /**
     * Trouver toutes les notes
     */
    public List<Note> findAll() throws SQLException {
        String sql = "SELECT * FROM Note";
        Statement stmt = null;
        ResultSet rs = null;
        List<Note> notes = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Note note = new Note();
                note.setNoteId(rs.getInt("Note_ID"));
                // Récupérer l'inscription associée
                InscriptionDAO inscriptionDAO = new InscriptionDAO(connection);
                Inscription inscription = inscriptionDAO.findById(rs.getInt("Inscription_ID"));
                note.setInscription(inscription);
                note.setNote(rs.getFloat("Note"));
                notes.add(note);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return notes;
    }

    /**
     * Trouver les notes par Inscription_ID
     */
    public List<Note> findByInscriptionId(int inscriptionId) throws SQLException {
        String sql = "SELECT * FROM Note WHERE Inscription_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<Note> notes = new ArrayList<>();
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, inscriptionId);
            rs = ps.executeQuery();
            while (rs.next()) {
                Note note = new Note();
                note.setNoteId(rs.getInt("Note_ID"));
                // Récupérer l'inscription associée
                InscriptionDAO inscriptionDAO = new InscriptionDAO(connection);
                Inscription inscription = inscriptionDAO.findById(rs.getInt("Inscription_ID"));
                note.setInscription(inscription);
                note.setNote(rs.getFloat("Note"));
                notes.add(note);
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return notes;
    }

    /**
     * Sauvegarder une nouvelle note
     */
    public void save(Note note) throws SQLException {
        String sql = "INSERT INTO Note (Inscription_ID, Note) VALUES (?, ?)";
        PreparedStatement ps = null;
        ResultSet generatedKeys = null;
        try {
            ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, note.getInscription().getInscriptionId());
            ps.setFloat(2, note.getNote());
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    note.setNoteId(generatedKeys.getInt(1));
                }
            }
            connection.commit();
            System.out.println("Note saved successfully with ID: " + note.getNoteId());
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (ps != null) ps.close();
        }
    }

    /**
     * Mettre à jour une note existante
     */
    public void update(Note note) throws SQLException {
        String sql = "UPDATE Note SET Inscription_ID = ?, Note = ? WHERE Note_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, note.getInscription().getInscriptionId());
            ps.setFloat(2, note.getNote());
            ps.setInt(3, note.getNoteId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Note(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    /**
     * Supprimer une note par son ID
     */
    public void delete(int noteId) throws SQLException {
        String sql = "DELETE FROM Note WHERE Note_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, noteId);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Note(s) deleted successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    /**
     * Fermer la connexion
     */
    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}
