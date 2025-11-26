package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Enseignant;
import main.java.com.example.model.Departement;

public class EnseignantDAO {
    private Connection connection;

    public EnseignantDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public EnseignantDAO(Connection connection) {
        this.connection = connection;
    }

    public Enseignant findById(int id) throws SQLException {
        String sql = "SELECT * FROM Enseignant WHERE Enseignant_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Enseignant enseignant = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                enseignant = new Enseignant();
                enseignant.setEnseignantId(rs.getInt("Enseignant_ID"));
                enseignant.setNom(rs.getString("Nom"));
                enseignant.setPrenom(rs.getString("Prenom"));
                enseignant.setGrade(rs.getString("Grade"));
                enseignant.setTelephone(rs.getString("Telephone"));
                enseignant.setFax(rs.getString("Fax"));
                enseignant.setEmail(rs.getString("Email"));
                // Récupérer le département associé
                DepartementDAO departementDAO = new DepartementDAO(connection);
                Departement departement = departementDAO.findById(rs.getInt("Departement_ID"));
                enseignant.setDepartement(departement);
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return enseignant;
    }

    public List<Enseignant> findAll() throws SQLException {
        String sql = "SELECT * FROM Enseignant";
        Statement stmt = null;
        ResultSet rs = null;
        List<Enseignant> enseignants = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Enseignant enseignant = new Enseignant();
                enseignant.setEnseignantId(rs.getInt("Enseignant_ID"));
                enseignant.setNom(rs.getString("Nom"));
                enseignant.setPrenom(rs.getString("Prenom"));
                enseignant.setGrade(rs.getString("Grade"));
                enseignant.setTelephone(rs.getString("Telephone"));
                enseignant.setFax(rs.getString("Fax"));
                enseignant.setEmail(rs.getString("Email"));
                // Récupérer le département associé
                DepartementDAO departementDAO = new DepartementDAO(connection);
                Departement departement = departementDAO.findById(rs.getInt("Departement_ID"));
                enseignant.setDepartement(departement);
                enseignants.add(enseignant);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return enseignants;
    }

    public void save(Enseignant enseignant) throws SQLException {
        String sql = "INSERT INTO Enseignant (Departement_ID, Nom, Prenom, Grade, Telephone, Fax, Email) VALUES (?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = null;
        ResultSet generatedKeys = null;
        try {
            ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, enseignant.getDepartement().getDepartementId());
            ps.setString(2, enseignant.getNom());
            ps.setString(3, enseignant.getPrenom());
            ps.setString(4, enseignant.getGrade());
            ps.setString(5, enseignant.getTelephone());
            ps.setString(6, enseignant.getFax());
            ps.setString(7, enseignant.getEmail());
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    enseignant.setEnseignantId(generatedKeys.getInt(1));
                }
            }
            connection.commit();
            System.out.println("Enseignant saved successfully with ID: " + enseignant.getEnseignantId());
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (ps != null) ps.close();
        }
    }

    public void update(Enseignant enseignant) throws SQLException {
        String sql = "UPDATE Enseignant SET Departement_ID = ?, Nom = ?, Prenom = ?, Grade = ?, Telephone = ?, Fax = ?, Email = ? WHERE Enseignant_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, enseignant.getDepartement().getDepartementId());
            ps.setString(2, enseignant.getNom());
            ps.setString(3, enseignant.getPrenom());
            ps.setString(4, enseignant.getGrade());
            ps.setString(5, enseignant.getTelephone());
            ps.setString(6, enseignant.getFax());
            ps.setString(7, enseignant.getEmail());
            ps.setInt(8, enseignant.getEnseignantId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Enseignant(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Enseignant WHERE Enseignant_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Enseignant(s) deleted successfully");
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
