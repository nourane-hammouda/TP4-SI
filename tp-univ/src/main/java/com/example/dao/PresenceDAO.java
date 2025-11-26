package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Presence;
import main.java.com.example.model.Seminaire;
import main.java.com.example.model.Etudiant;

public class PresenceDAO {
    private Connection connection;

    public PresenceDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public PresenceDAO(Connection connection) {
        this.connection = connection;
    }

    public Presence findById(int seminaireId, int etudiantId) throws SQLException {
        String sql = "SELECT * FROM Presence WHERE Seminaire_ID = ? AND Etudiant_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Presence presence = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, seminaireId);
            ps.setInt(2, etudiantId);
            rs = ps.executeQuery();
            if (rs.next()) {
                presence = new Presence();
                // Récupérer le séminaire et l'étudiant
                SeminaireDAO seminaireDAO = new SeminaireDAO(connection);
                Seminaire seminaire = seminaireDAO.findById(rs.getInt("Seminaire_ID"));
                presence.setSeminaire(seminaire);
                EtudiantDAO etudiantDAO = new EtudiantDAO(connection);
                Etudiant etudiant = etudiantDAO.findById(rs.getInt("Etudiant_ID"));
                presence.setEtudiant(etudiant);
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return presence;
    }

    public List<Presence> findAll() throws SQLException {
        String sql = "SELECT * FROM Presence";
        Statement stmt = null;
        ResultSet rs = null;
        List<Presence> presences = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Presence presence = new Presence();
                // Récupérer le séminaire et l'étudiant
                SeminaireDAO seminaireDAO = new SeminaireDAO(connection);
                Seminaire seminaire = seminaireDAO.findById(rs.getInt("Seminaire_ID"));
                presence.setSeminaire(seminaire);
                EtudiantDAO etudiantDAO = new EtudiantDAO(connection);
                Etudiant etudiant = etudiantDAO.findById(rs.getInt("Etudiant_ID"));
                presence.setEtudiant(etudiant);
                presences.add(presence);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return presences;
    }

    public void save(Presence presence) throws SQLException {
        String sql = "INSERT INTO Presence (Seminaire_ID, Etudiant_ID) VALUES (?, ?)";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, presence.getSeminaire().getSeminaireId());
            ps.setInt(2, presence.getEtudiant().getEtudiantId());
            int affectedRows = ps.executeUpdate();
            connection.commit();
            System.out.println(affectedRows + " Presence(s) saved successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int seminaireId, int etudiantId) throws SQLException {
        String sql = "DELETE FROM Presence WHERE Seminaire_ID = ? AND Etudiant_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, seminaireId);
            ps.setInt(2, etudiantId);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Presence(s) deleted successfully");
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
