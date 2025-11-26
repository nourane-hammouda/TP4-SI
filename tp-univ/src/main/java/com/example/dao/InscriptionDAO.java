package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Enseignement;
import main.java.com.example.model.Etudiant;
import main.java.com.example.model.Inscription;

public class InscriptionDAO {
    private Connection connection;

    public InscriptionDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public InscriptionDAO(Connection connection) {
        this.connection = connection;
    }

    public Inscription findById(int id) throws SQLException {
        String sql = "SELECT * FROM Inscription WHERE Inscription_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Inscription inscription = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                inscription = new Inscription();
                inscription.setInscriptionId(rs.getInt("Inscription_ID"));
                // Récupérer l'étudiant et l'enseignement
                EtudiantDAO etudiantDAO = new EtudiantDAO(connection);
                Etudiant etudiant = etudiantDAO.findById(rs.getInt("Etudiant_ID"));
                inscription.setEtudiant(etudiant);
                EnseignementDAO enseignementDAO = new EnseignementDAO(connection);
                Enseignement enseignement = enseignementDAO.findById(rs.getInt("Enseignement_ID"));
                inscription.setEnseignement(enseignement);
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return inscription;
    }

    public List<Inscription> findAll() throws SQLException {
        String sql = "SELECT * FROM Inscription";
        Statement stmt = null;
        ResultSet rs = null;
        List<Inscription> inscriptions = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Inscription inscription = new Inscription();
                inscription.setInscriptionId(rs.getInt("Inscription_ID"));
                // Récupérer l'étudiant et l'enseignement
                EtudiantDAO etudiantDAO = new EtudiantDAO(connection);
                Etudiant etudiant = etudiantDAO.findById(rs.getInt("Etudiant_ID"));
                inscription.setEtudiant(etudiant);
                EnseignementDAO enseignementDAO = new EnseignementDAO(connection);
                Enseignement enseignement = enseignementDAO.findById(rs.getInt("Enseignement_ID"));
                inscription.setEnseignement(enseignement);
                inscriptions.add(inscription);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return inscriptions;
    }

    public void save(Inscription inscription) throws SQLException {
        String sql = "INSERT INTO Inscription (Etudiant_ID, Enseignement_ID, Master_ID) VALUES (?, ?, ?)";
        PreparedStatement ps = null;
        ResultSet generatedKeys = null;
        try {
            ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, inscription.getEtudiant().getEtudiantId());
            ps.setInt(2, inscription.getEnseignement().getEnseignementId());
            ps.setInt(3, inscription.getEnseignement().getMaster().getMasterId());
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    inscription.setInscriptionId(generatedKeys.getInt(1));
                }
            }
            connection.commit();
            System.out.println("Inscription saved successfully with ID: " + inscription.getInscriptionId());
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (ps != null) ps.close();
        }
    }

    public void update(Inscription inscription) throws SQLException {
        String sql = "UPDATE Inscription SET Etudiant_ID = ?, Enseignement_ID = ?, Master_ID = ? WHERE Inscription_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, inscription.getEtudiant().getEtudiantId());
            ps.setInt(2, inscription.getEnseignement().getEnseignementId());
            ps.setInt(3, inscription.getEnseignement().getMaster().getMasterId());
            ps.setInt(4, inscription.getInscriptionId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Inscription(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Inscription WHERE Inscription_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Inscription(s) deleted successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}
