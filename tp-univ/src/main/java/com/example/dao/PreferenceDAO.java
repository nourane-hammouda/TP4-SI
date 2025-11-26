package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Enseignement;
import main.java.com.example.model.Etudiant;
import main.java.com.example.model.Preference;

public class PreferenceDAO {
    private Connection connection;

    public PreferenceDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public PreferenceDAO(Connection connection) {
        this.connection = connection;
    }

    public Preference findById(int id) throws SQLException {
        String sql = "SELECT * FROM Preference WHERE Preference_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Preference preference = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                preference = new Preference();
                preference.setPreferenceId(rs.getInt("Preference_ID"));
                // Récupérer l'étudiant et l'enseignement
                EtudiantDAO etudiantDAO = new EtudiantDAO(connection);
                Etudiant etudiant = etudiantDAO.findById(rs.getInt("Etudiant_ID"));
                preference.setEtudiant(etudiant);
                EnseignementDAO enseignementDAO = new EnseignementDAO(connection);
                Enseignement enseignement = enseignementDAO.findById(rs.getInt("Enseignement_ID"));
                preference.setEnseignement(enseignement);
                preference.setPreference(rs.getInt("Preference"));
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return preference;
    }

    public List<Preference> findAll() throws SQLException {
        String sql = "SELECT * FROM Preference";
        Statement stmt = null;
        ResultSet rs = null;
        List<Preference> preferences = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Preference preference = new Preference();
                preference.setPreferenceId(rs.getInt("Preference_ID"));
                // Récupérer l'étudiant et l'enseignement
                EtudiantDAO etudiantDAO = new EtudiantDAO(connection);
                Etudiant etudiant = etudiantDAO.findById(rs.getInt("Etudiant_ID"));
                preference.setEtudiant(etudiant);
                EnseignementDAO enseignementDAO = new EnseignementDAO(connection);
                Enseignement enseignement = enseignementDAO.findById(rs.getInt("Enseignement_ID"));
                preference.setEnseignement(enseignement);
                preference.setPreference(rs.getInt("Preference"));
                preferences.add(preference);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return preferences;
    }

    public void save(Preference preference) throws SQLException {
        String sql = "INSERT INTO Preference (Etudiant_ID, Enseignement_ID, Master_ID, Preference) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = null;
        ResultSet generatedKeys = null;
        try {
            ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, preference.getEtudiant().getEtudiantId());
            ps.setInt(2, preference.getEnseignement().getEnseignementId());
            ps.setInt(3, preference.getEnseignement().getMaster().getMasterId());
            ps.setInt(4, preference.getPreference());
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    preference.setPreferenceId(generatedKeys.getInt(1));
                }
            }
            connection.commit();
            System.out.println("Preference saved successfully with ID: " + preference.getPreferenceId());
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (ps != null) ps.close();
        }
    }

    public void update(Preference preference) throws SQLException {
        String sql = "UPDATE Preference SET Etudiant_ID = ?, Enseignement_ID = ?, Master_ID = ?, Preference = ? WHERE Preference_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, preference.getEtudiant().getEtudiantId());
            ps.setInt(2, preference.getEnseignement().getEnseignementId());
            ps.setInt(3, preference.getEnseignement().getMaster().getMasterId());
            ps.setInt(4, preference.getPreference());
            ps.setInt(5, preference.getPreferenceId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Preference(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Preference WHERE Preference_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Preference(s) deleted successfully");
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
