package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Affectation;
import main.java.com.example.model.Salle;
import main.java.com.example.model.Master;

public class AffectationDAO {
    private Connection connection;

    public AffectationDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public AffectationDAO(Connection connection) {
        this.connection = connection;
    }

    public Affectation findById(int id) throws SQLException {
        String sql = "SELECT * FROM Affectation WHERE Affectation_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Affectation affectation = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                affectation = new Affectation();
                affectation.setAffectationId(rs.getInt("Affectation_ID"));
                // Récupérer la salle et le master
                SalleDAO salleDAO = new SalleDAO(connection);
                Salle salle = salleDAO.findById(rs.getString("Batiment"), rs.getString("Numero_Salle"));
                affectation.setSalle(salle);
                MasterDAO masterDAO = new MasterDAO(connection);
                Master master = masterDAO.findById(rs.getInt("Master_ID"));
                affectation.setMaster(master);
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return affectation;
    }

    public List<Affectation> findAll() throws SQLException {
        String sql = "SELECT * FROM Affectation";
        Statement stmt = null;
        ResultSet rs = null;
        List<Affectation> affectations = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Affectation affectation = new Affectation();
                affectation.setAffectationId(rs.getInt("Affectation_ID"));
                // Récupérer la salle et le master
                SalleDAO salleDAO = new SalleDAO(connection);
                Salle salle = salleDAO.findById(rs.getString("Batiment"), rs.getString("Numero_Salle"));
                affectation.setSalle(salle);
                MasterDAO masterDAO = new MasterDAO(connection);
                Master master = masterDAO.findById(rs.getInt("Master_ID"));
                affectation.setMaster(master);
                affectations.add(affectation);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return affectations;
    }

    public void save(Affectation affectation) throws SQLException {
        String sql = "INSERT INTO Affectation (Batiment, Numero_Salle, Master_ID) VALUES (?, ?, ?)";
        PreparedStatement ps = null;
        ResultSet generatedKeys = null;
        try {
            ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, affectation.getSalle().getBatiment());
            ps.setString(2, affectation.getSalle().getNumeroSalle());
            ps.setInt(3, affectation.getMaster().getMasterId());
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    affectation.setAffectationId(generatedKeys.getInt(1));
                }
            }
            connection.commit();
            System.out.println("Affectation saved successfully with ID: " + affectation.getAffectationId());
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (ps != null) ps.close();
        }
    }

    public void update(Affectation affectation) throws SQLException {
        String sql = "UPDATE Affectation SET Batiment = ?, Numero_Salle = ?, Master_ID = ? WHERE Affectation_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, affectation.getSalle().getBatiment());
            ps.setString(2, affectation.getSalle().getNumeroSalle());
            ps.setInt(3, affectation.getMaster().getMasterId());
            ps.setInt(4, affectation.getAffectationId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Affectation(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Affectation WHERE Affectation_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Affectation(s) deleted successfully");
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
