package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Enseignant;
import main.java.com.example.model.Enseignement;
import main.java.com.example.model.Master;

public class EnseignementDAO {
    private Connection connection;

    public EnseignementDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public EnseignementDAO(Connection connection) {
        this.connection = connection;
    }
    public List<Enseignement> findByNom(String nom) throws SQLException {
        List<Enseignement> enseignements = new ArrayList<>();
        String sql = "SELECT * FROM Enseignement WHERE Intitule LIKE ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + nom + "%");
            rs = ps.executeQuery();
            while (rs.next()) {
                Enseignement enseignement = new Enseignement();
                enseignement.setEnseignementId(rs.getInt("Enseignement_ID"));
                enseignement.setIntitule(rs.getString("Intitule"));
                enseignement.setDescription(rs.getString("Description"));
                enseignement.setObligatoire(rs.getString("Obligatoire"));
    
                // Récupérer le master et l'enseignant
                MasterDAO masterDAO = new MasterDAO(connection);
                Master master = masterDAO.findById(rs.getInt("Master_ID"));
                enseignement.setMaster(master);
    
                EnseignantDAO enseignantDAO = new EnseignantDAO(connection);
                Enseignant enseignant = enseignantDAO.findById(rs.getInt("Enseignant_ID"));
                enseignement.setEnseignant(enseignant);
    
                enseignements.add(enseignement);
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return enseignements;
    }
    

    public Enseignement findById(int enseignementId) throws SQLException {
        // Vous devez décider comment gérer le masterId dans ce cas.
        // Par exemple, vous pouvez chercher tous les enseignements avec cet enseignementId
        // et retourner le premier trouvé, ou retourner null si aucun n'est trouvé.
        String sql = "SELECT * FROM Enseignement WHERE Enseignement_ID = ? LIMIT 1";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Enseignement enseignement = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, enseignementId);
            rs = ps.executeQuery();
            if (rs.next()) {
                enseignement = new Enseignement();
                enseignement.setEnseignementId(rs.getInt("Enseignement_ID"));
                enseignement.setIntitule(rs.getString("Intitule"));
                enseignement.setDescription(rs.getString("Description"));
                enseignement.setObligatoire(rs.getString("Obligatoire"));
    
                // Récupérer le master et l'enseignant
                MasterDAO masterDAO = new MasterDAO(connection);
                Master master = masterDAO.findById(rs.getInt("Master_ID"));
                enseignement.setMaster(master);
    
                EnseignantDAO enseignantDAO = new EnseignantDAO(connection);
                Enseignant enseignant = enseignantDAO.findById(rs.getInt("Enseignant_ID"));
                enseignement.setEnseignant(enseignant);
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return enseignement;
    }
    

    public List<Enseignement> findAll() throws SQLException {
        String sql = "SELECT * FROM Enseignement";
        Statement stmt = null;
        ResultSet rs = null;
        List<Enseignement> enseignements = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Enseignement enseignement = new Enseignement();
                enseignement.setEnseignementId(rs.getInt("Enseignement_ID"));
                // Récupérer le master et l'enseignant
                MasterDAO masterDAO = new MasterDAO(connection);
                Master master = masterDAO.findById(rs.getInt("Master_ID"));
                enseignement.setMaster(master);
                enseignement.setIntitule(rs.getString("Intitule"));
                enseignement.setDescription(rs.getString("Description"));
                enseignement.setObligatoire(rs.getString("Obligatoire"));
                EnseignantDAO enseignantDAO = new EnseignantDAO(connection);
                Enseignant enseignant = enseignantDAO.findById(rs.getInt("Enseignant_ID"));
                enseignement.setEnseignant(enseignant);
                enseignements.add(enseignement);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return enseignements;
    }

    public void save(Enseignement enseignement) throws SQLException {
        String sql = "INSERT INTO Enseignement (Enseignement_ID, Master_ID, Intitule, Description, Obligatoire, Enseignant_ID) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, enseignement.getEnseignementId());
            ps.setInt(2, enseignement.getMaster().getMasterId());
            ps.setString(3, enseignement.getIntitule());
            ps.setString(4, enseignement.getDescription());
            ps.setString(5, enseignement.getObligatoire());
            ps.setInt(6, enseignement.getEnseignant().getEnseignantId());
            int affectedRows = ps.executeUpdate();
            connection.commit();
            System.out.println(affectedRows + " Enseignement(s) saved successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void update(Enseignement enseignement) throws SQLException {
        String sql = "UPDATE Enseignement SET Intitule = ?, Description = ?, Obligatoire = ?, Enseignant_ID = ? WHERE Enseignement_ID = ? AND Master_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, enseignement.getIntitule());
            ps.setString(2, enseignement.getDescription());
            ps.setString(3, enseignement.getObligatoire());
            ps.setInt(4, enseignement.getEnseignant().getEnseignantId());
            ps.setInt(5, enseignement.getEnseignementId());
            ps.setInt(6, enseignement.getMaster().getMasterId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Enseignement(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int enseignementId) throws SQLException {
        String sql = "DELETE FROM Enseignement WHERE Enseignement_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, enseignementId);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Enseignement(s) deleted successfully");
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
