package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Candidature;
import main.java.com.example.model.Etudiant;
import main.java.com.example.model.Master;

public class CandidatureDAO {
    private Connection connection;

    public CandidatureDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public CandidatureDAO(Connection connection) {
        this.connection = connection;
    }

    public Candidature findById(int etudiantId, int masterId) throws SQLException {
        String sql = "SELECT * FROM Candidature WHERE Etudiant_ID = ? AND Master_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Candidature candidature = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, etudiantId);
            ps.setInt(2, masterId);
            rs = ps.executeQuery();
            if (rs.next()) {
                candidature = new Candidature();
                // Récupérer l'étudiant et le master
                EtudiantDAO etudiantDAO = new EtudiantDAO(connection);
                Etudiant etudiant = etudiantDAO.findById(rs.getInt("Etudiant_ID"));
                candidature.setEtudiant(etudiant);
                MasterDAO masterDAO = new MasterDAO(connection);
                Master master = masterDAO.findById(rs.getInt("Master_ID"));
                candidature.setMaster(master);
                candidature.setPreference(rs.getInt("Preference"));
                candidature.setConfirmee(rs.getBoolean("Confirmee"));
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return candidature;
    }

    public List<Candidature> findAll() throws SQLException {
        String sql = "SELECT * FROM Candidature";
        Statement stmt = null;
        ResultSet rs = null;
        List<Candidature> candidatures = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Candidature candidature = new Candidature();
                // Récupérer l'étudiant et le master
                EtudiantDAO etudiantDAO = new EtudiantDAO(connection);
                Etudiant etudiant = etudiantDAO.findById(rs.getInt("Etudiant_ID"));
                candidature.setEtudiant(etudiant);
                MasterDAO masterDAO = new MasterDAO(connection);
                Master master = masterDAO.findById(rs.getInt("Master_ID"));
                candidature.setMaster(master);
                candidature.setPreference(rs.getInt("Preference"));
                candidature.setConfirmee(rs.getBoolean("Confirmee"));
                candidatures.add(candidature);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return candidatures;
    }

    public void save(Candidature candidature) throws SQLException {
        String sql = "INSERT INTO Candidature (Etudiant_ID, Master_ID, Preference, Confirmee) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, candidature.getEtudiant().getEtudiantId());
            ps.setInt(2, candidature.getMaster().getMasterId());
            ps.setInt(3, candidature.getPreference());
            ps.setBoolean(4, candidature.isConfirmee());
            int affectedRows = ps.executeUpdate();
            connection.commit();
            System.out.println(affectedRows + " Candidature(s) saved successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void update(Candidature candidature) throws SQLException {
        String sql = "UPDATE Candidature SET Preference = ?, Confirmee = ? WHERE Etudiant_ID = ? AND Master_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, candidature.getPreference());
            ps.setBoolean(2, candidature.isConfirmee());
            ps.setInt(3, candidature.getEtudiant().getEtudiantId());
            ps.setInt(4, candidature.getMaster().getMasterId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Candidature(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int etudiantId, int masterId) throws SQLException {
        String sql = "DELETE FROM Candidature WHERE Etudiant_ID = ? AND Master_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, etudiantId);
            ps.setInt(2, masterId);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Candidature(s) deleted successfully");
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
