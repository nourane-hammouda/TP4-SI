package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Stage;
import main.java.com.example.model.Etudiant;

public class StageDAO {
    private Connection connection;

    public StageDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public StageDAO(Connection connection) {
        this.connection = connection;
    }

    public Stage findById(int stageId, int etudiantId) throws SQLException {
        String sql = "SELECT * FROM Stage WHERE Stage_ID = ? AND Etudiant_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Stage stage = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, stageId);
            ps.setInt(2, etudiantId);
            rs = ps.executeQuery();
            if (rs.next()) {
                stage = new Stage();
                stage.setStageId(rs.getInt("Stage_ID"));
                // Récupérer l'étudiant
                EtudiantDAO etudiantDAO = new EtudiantDAO(connection);
                Etudiant etudiant = etudiantDAO.findById(rs.getInt("Etudiant_ID"));
                stage.setEtudiant(etudiant);
                stage.setDescriptif(rs.getString("Descriptif"));
                stage.setEntreprise(rs.getString("Entreprise"));
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return stage;
    }

    public List<Stage> findAll() throws SQLException {
        String sql = "SELECT * FROM Stage";
        Statement stmt = null;
        ResultSet rs = null;
        List<Stage> stages = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Stage stage = new Stage();
                stage.setStageId(rs.getInt("Stage_ID"));
                // Récupérer l'étudiant
                EtudiantDAO etudiantDAO = new EtudiantDAO(connection);
                Etudiant etudiant = etudiantDAO.findById(rs.getInt("Etudiant_ID"));
                stage.setEtudiant(etudiant);
                stage.setDescriptif(rs.getString("Descriptif"));
                stage.setEntreprise(rs.getString("Entreprise"));
                stages.add(stage);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return stages;
    }

    public void save(Stage stage) throws SQLException {
        String sql = "INSERT INTO Stage (Stage_ID, Etudiant_ID, Descriptif, Entreprise) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, stage.getStageId());
            ps.setInt(2, stage.getEtudiant().getEtudiantId());
            ps.setString(3, stage.getDescriptif());
            ps.setString(4, stage.getEntreprise());
            int affectedRows = ps.executeUpdate();
            connection.commit();
            System.out.println(affectedRows + " Stage(s) saved successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void update(Stage stage) throws SQLException {
        String sql = "UPDATE Stage SET Descriptif = ?, Entreprise = ? WHERE Stage_ID = ? AND Etudiant_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, stage.getDescriptif());
            ps.setString(2, stage.getEntreprise());
            ps.setInt(3, stage.getStageId());
            ps.setInt(4, stage.getEtudiant().getEtudiantId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Stage(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int stageId, int etudiantId) throws SQLException {
        String sql = "DELETE FROM Stage WHERE Stage_ID = ? AND Etudiant_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, stageId);
            ps.setInt(2, etudiantId);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Stage(s) deleted successfully");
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
