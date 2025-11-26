package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Biblio;
import main.java.com.example.model.Enseignement;

public class BiblioDAO {
    private Connection connection;

    public BiblioDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public BiblioDAO(Connection connection) {
        this.connection = connection;
    }

    public Biblio findById(int id) throws SQLException {
        String sql = "SELECT * FROM Biblio WHERE Biblio_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Biblio biblio = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                biblio = new Biblio();
                biblio.setBiblioId(rs.getInt("Biblio_ID"));
                // Récupérer l'enseignement
                EnseignementDAO enseignementDAO = new EnseignementDAO(connection);
                Enseignement enseignement = enseignementDAO.findById(rs.getInt("Enseignement_ID"));
                biblio.setEnseignement(enseignement);
                biblio.setIsbnLivre(rs.getString("ISBN_Livre"));
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return biblio;
    }

    public List<Biblio> findAll() throws SQLException {
        String sql = "SELECT * FROM Biblio";
        Statement stmt = null;
        ResultSet rs = null;
        List<Biblio> biblioList = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Biblio biblio = new Biblio();
                biblio.setBiblioId(rs.getInt("Biblio_ID"));
                // Récupérer l'enseignement
                EnseignementDAO enseignementDAO = new EnseignementDAO(connection);
                Enseignement enseignement = enseignementDAO.findById(rs.getInt("Enseignement_ID"));
                biblio.setEnseignement(enseignement);
                biblio.setIsbnLivre(rs.getString("ISBN_Livre"));
                biblioList.add(biblio);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return biblioList;
    }

    public void save(Biblio biblio) throws SQLException {
        String sql = "INSERT INTO Biblio (Enseignement_ID, Master_ID, ISBN_Livre) VALUES (?, ?, ?)";
        PreparedStatement ps = null;
        ResultSet generatedKeys = null;
        try {
            ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, biblio.getEnseignement().getEnseignementId());
            ps.setInt(2, biblio.getEnseignement().getMaster().getMasterId());
            ps.setString(3, biblio.getIsbnLivre());
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    biblio.setBiblioId(generatedKeys.getInt(1));
                }
            }
            connection.commit();
            System.out.println("Biblio saved successfully with ID: " + biblio.getBiblioId());
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (ps != null) ps.close();
        }
    }

    public void update(Biblio biblio) throws SQLException {
        String sql = "UPDATE Biblio SET Enseignement_ID = ?, Master_ID = ?, ISBN_Livre = ? WHERE Biblio_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, biblio.getEnseignement().getEnseignementId());
            ps.setInt(2, biblio.getEnseignement().getMaster().getMasterId());
            ps.setString(3, biblio.getIsbnLivre());
            ps.setInt(4, biblio.getBiblioId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Biblio(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Biblio WHERE Biblio_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Biblio(s) deleted successfully");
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
