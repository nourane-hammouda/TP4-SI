package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Departement;

public class DepartementDAO {
    private Connection connection;

    public DepartementDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public DepartementDAO(Connection connection) {
        this.connection = connection;
    }
    public List<Departement> findByNom(String nom) throws SQLException {
        List<Departement> departements = new ArrayList<>();
        String sql = "SELECT * FROM Departement WHERE Nom_Departement LIKE ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + nom + "%");
            rs = ps.executeQuery();
            while (rs.next()) {
                Departement departement = new Departement();
                departement.setDepartementId(rs.getInt("Departement_ID"));
                departement.setNomDepartement(rs.getString("Nom_Departement"));
                departements.add(departement);
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return departements;
    }
    

    public Departement findById(int id) throws SQLException {
        String sql = "SELECT * FROM Departement WHERE Departement_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Departement departement = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                departement = new Departement();
                departement.setDepartementId(rs.getInt("Departement_ID"));
                departement.setNomDepartement(rs.getString("Nom_Departement"));
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return departement;
    }

    public List<Departement> findAll() throws SQLException {
        String sql = "SELECT * FROM Departement";
        Statement stmt = null;
        ResultSet rs = null;
        List<Departement> departements = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Departement departement = new Departement();
                departement.setDepartementId(rs.getInt("Departement_ID"));
                departement.setNomDepartement(rs.getString("Nom_Departement"));
                departements.add(departement);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return departements;
    }

    public void save(Departement departement) throws SQLException {
        String sql = "INSERT INTO Departement (Nom_Departement) VALUES (?)";
        PreparedStatement ps = null;
        ResultSet generatedKeys = null;
        try {
            ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, departement.getNomDepartement());
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    departement.setDepartementId(generatedKeys.getInt(1));
                }
            }
            connection.commit();
            System.out.println("Departement saved successfully with ID: " + departement.getDepartementId());
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (ps != null) ps.close();
        }
    }

    public void update(Departement departement) throws SQLException {
        String sql = "UPDATE Departement SET Nom_Departement = ? WHERE Departement_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, departement.getNomDepartement());
            ps.setInt(2, departement.getDepartementId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Departement(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Departement WHERE Departement_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Departement(s) deleted successfully");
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
