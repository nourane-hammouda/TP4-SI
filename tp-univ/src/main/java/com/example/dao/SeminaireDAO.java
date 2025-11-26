package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Seminaire;
import main.java.com.example.model.Master;

public class SeminaireDAO {
    private Connection connection;

    public SeminaireDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public SeminaireDAO(Connection connection) {
        this.connection = connection;
    }

    public Seminaire findById(int id) throws SQLException {
        String sql = "SELECT * FROM Seminaire WHERE Seminaire_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Seminaire seminaire = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                seminaire = new Seminaire();
                seminaire.setSeminaireId(rs.getInt("Seminaire_ID"));
                // Récupérer le master
                MasterDAO masterDAO = new MasterDAO(connection);
                Master master = masterDAO.findById(rs.getInt("Master_ID"));
                seminaire.setMaster(master);
                seminaire.setEntreprise(rs.getString("Entreprise"));
                seminaire.setConfirmee(rs.getBoolean("Confirmee"));
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return seminaire;
    }

    public List<Seminaire> findAll() throws SQLException {
        String sql = "SELECT * FROM Seminaire";
        Statement stmt = null;
        ResultSet rs = null;
        List<Seminaire> seminaires = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Seminaire seminaire = new Seminaire();
                seminaire.setSeminaireId(rs.getInt("Seminaire_ID"));
                // Récupérer le master
                MasterDAO masterDAO = new MasterDAO(connection);
                Master master = masterDAO.findById(rs.getInt("Master_ID"));
                seminaire.setMaster(master);
                seminaire.setEntreprise(rs.getString("Entreprise"));
                seminaire.setConfirmee(rs.getBoolean("Confirmee"));
                seminaires.add(seminaire);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return seminaires;
    }

    public void save(Seminaire seminaire) throws SQLException {
        String sql = "INSERT INTO Seminaire (Master_ID, Entreprise, Confirmee) VALUES (?, ?, ?)";
        PreparedStatement ps = null;
        ResultSet generatedKeys = null;
        try {
            ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, seminaire.getMaster().getMasterId());
            ps.setString(2, seminaire.getEntreprise());
            ps.setBoolean(3, seminaire.isConfirmee());
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    seminaire.setSeminaireId(generatedKeys.getInt(1));
                }
            }
            connection.commit();
            System.out.println("Seminaire saved successfully with ID: " + seminaire.getSeminaireId());
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (ps != null) ps.close();
        }
    }

    public void update(Seminaire seminaire) throws SQLException {
        String sql = "UPDATE Seminaire SET Master_ID = ?, Entreprise = ?, Confirmee = ? WHERE Seminaire_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, seminaire.getMaster().getMasterId());
            ps.setString(2, seminaire.getEntreprise());
            ps.setBoolean(3, seminaire.isConfirmee());
            ps.setInt(4, seminaire.getSeminaireId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Seminaire(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Seminaire WHERE Seminaire_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Seminaire(s) deleted successfully");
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
