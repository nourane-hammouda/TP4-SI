package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Salle;

public class SalleDAO {
    private Connection connection;

    public SalleDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public SalleDAO(Connection connection) {
        this.connection = connection;
    }

    public Salle findById(String batiment, String numeroSalle) throws SQLException {
        String sql = "SELECT * FROM Salle WHERE Batiment = ? AND Numero_Salle = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Salle salle = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, batiment);
            ps.setString(2, numeroSalle);
            rs = ps.executeQuery();
            if (rs.next()) {
                salle = new Salle();
                salle.setBatiment(rs.getString("Batiment"));
                salle.setNumeroSalle(rs.getString("Numero_Salle"));
                salle.setCapacite(rs.getInt("Capacite"));
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return salle;
    }

    public List<Salle> findAll() throws SQLException {
        String sql = "SELECT * FROM Salle";
        Statement stmt = null;
        ResultSet rs = null;
        List<Salle> salles = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Salle salle = new Salle();
                salle.setBatiment(rs.getString("Batiment"));
                salle.setNumeroSalle(rs.getString("Numero_Salle"));
                salle.setCapacite(rs.getInt("Capacite"));
                salles.add(salle);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return salles;
    }

    public void save(Salle salle) throws SQLException {
        String sql = "INSERT INTO Salle (Batiment, Numero_Salle, Capacite) VALUES (?, ?, ?)";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, salle.getBatiment());
            ps.setString(2, salle.getNumeroSalle());
            ps.setInt(3, salle.getCapacite());
            int affectedRows = ps.executeUpdate();
            connection.commit();
            System.out.println(affectedRows + " Salle(s) saved successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void update(Salle salle) throws SQLException {
        String sql = "UPDATE Salle SET Capacite = ? WHERE Batiment = ? AND Numero_Salle = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, salle.getCapacite());
            ps.setString(2, salle.getBatiment());
            ps.setString(3, salle.getNumeroSalle());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Salle(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(String batiment, String numeroSalle) throws SQLException {
        String sql = "DELETE FROM Salle WHERE Batiment = ? AND Numero_Salle = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, batiment);
            ps.setString(2, numeroSalle);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Salle(s) deleted successfully");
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
