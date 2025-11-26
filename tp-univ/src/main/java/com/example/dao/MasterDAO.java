package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Departement;
import main.java.com.example.model.Enseignant;
import main.java.com.example.model.Master;

public class MasterDAO {
    private Connection connection;

    public MasterDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public MasterDAO(Connection connection) {
        this.connection = connection;
    }

    public Master findById(int id) throws SQLException {
        String sql = "SELECT * FROM Master WHERE Master_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Master master = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                master = new Master();
                master.setMasterId(rs.getInt("Master_ID"));
                master.setNomMaster(rs.getString("Nom_Master"));
                // Récupérer le responsable et le département
                EnseignantDAO enseignantDAO = new EnseignantDAO(connection);
                Enseignant responsable = enseignantDAO.findById(rs.getInt("Responsable_ID"));
                master.setResponsable(responsable);
                DepartementDAO departementDAO = new DepartementDAO(connection);
                Departement departement = departementDAO.findById(rs.getInt("Departement_ID"));
                master.setDepartement(departement);
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return master;
    }
    public List<Master> findByNom(String nom) throws SQLException {
        List<Master> masters = new ArrayList<>();
        String sql = "SELECT * FROM Master WHERE Nom_Master LIKE ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + nom + "%");
            rs = ps.executeQuery();
            while (rs.next()) {
                Master master = new Master();
                master.setMasterId(rs.getInt("Master_ID"));
                master.setNomMaster(rs.getString("Nom_Master"));
                // Récupérer le responsable et le département
                EnseignantDAO enseignantDAO = new EnseignantDAO(connection);
                Enseignant responsable = enseignantDAO.findById(rs.getInt("Responsable_ID"));
                master.setResponsable(responsable);
                DepartementDAO departementDAO = new DepartementDAO(connection);
                Departement departement = departementDAO.findById(rs.getInt("Departement_ID"));
                master.setDepartement(departement);
                masters.add(master);
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return masters;
    }
    

    public List<Master> findAll() throws SQLException {
        String sql = "SELECT * FROM Master";
        Statement stmt = null;
        ResultSet rs = null;
        List<Master> masters = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Master master = new Master();
                master.setMasterId(rs.getInt("Master_ID"));
                master.setNomMaster(rs.getString("Nom_Master"));
                // Récupérer le responsable et le département
                EnseignantDAO enseignantDAO = new EnseignantDAO(connection);
                Enseignant responsable = enseignantDAO.findById(rs.getInt("Responsable_ID"));
                master.setResponsable(responsable);
                DepartementDAO departementDAO = new DepartementDAO(connection);
                Departement departement = departementDAO.findById(rs.getInt("Departement_ID"));
                master.setDepartement(departement);
                masters.add(master);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return masters;
    }

    public void save(Master master) throws SQLException {
        String sql = "INSERT INTO Master (Nom_Master, Responsable_ID, Departement_ID) VALUES (?, ?, ?)";
        PreparedStatement ps = null;
        ResultSet generatedKeys = null;
        try {
            ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, master.getNomMaster());
            ps.setInt(2, master.getResponsable().getEnseignantId());
            ps.setInt(3, master.getDepartement().getDepartementId());
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    master.setMasterId(generatedKeys.getInt(1));
                }
            }
            connection.commit();
            System.out.println("Master saved successfully with ID: " + master.getMasterId());
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (ps != null) ps.close();
        }
    }

    public void update(Master master) throws SQLException {
        String sql = "UPDATE Master SET Nom_Master = ?, Responsable_ID = ?, Departement_ID = ? WHERE Master_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, master.getNomMaster());
            ps.setInt(2, master.getResponsable().getEnseignantId());
            ps.setInt(3, master.getDepartement().getDepartementId());
            ps.setInt(4, master.getMasterId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Master(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Master WHERE Master_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Master(s) deleted successfully");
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
