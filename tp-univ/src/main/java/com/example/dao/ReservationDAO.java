package main.java.com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.example.jdbc.ConfigConnection;
import main.java.com.example.model.Enseignant;
import main.java.com.example.model.Enseignement;
import main.java.com.example.model.Reservation;
import main.java.com.example.model.Salle;

public class ReservationDAO {
    private Connection connection;

    public ReservationDAO() throws Exception {
        this.connection = ConfigConnection.getConnection();
        this.connection.setAutoCommit(false);
    }

    public ReservationDAO(Connection connection) {
        this.connection = connection;
    }

    public Reservation findById(int id) throws SQLException {
        String sql = "SELECT * FROM Reservation WHERE Reservation_ID = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        Reservation reservation = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                reservation = new Reservation();
                reservation.setReservationId(rs.getInt("Reservation_ID"));
                // Récupérer la salle, l'enseignement et l'enseignant
                SalleDAO salleDAO = new SalleDAO(connection);
                Salle salle = salleDAO.findById(rs.getString("Batiment"), rs.getString("Numero_Salle"));
                reservation.setSalle(salle);
                EnseignementDAO enseignementDAO = new EnseignementDAO(connection);
                Enseignement enseignement = enseignementDAO.findById(rs.getInt("Enseignement_ID"));
                reservation.setEnseignement(enseignement);
                EnseignantDAO enseignantDAO = new EnseignantDAO(connection);
                Enseignant enseignant = enseignantDAO.findById(rs.getInt("Enseignant_ID"));
                reservation.setEnseignant(enseignant);
                reservation.setDateResa(rs.getDate("Date_Resa"));
                reservation.setHeureDebut(rs.getString("Heure_Debut"));
                reservation.setHeureFin(rs.getString("Heure_Fin"));
                reservation.setNombreHeures(rs.getInt("Nombre_Heures"));
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return reservation;
    }

    public List<Reservation> findAll() throws SQLException {
        String sql = "SELECT * FROM Reservation";
        Statement stmt = null;
        ResultSet rs = null;
        List<Reservation> reservations = new ArrayList<>();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Reservation reservation = new Reservation();
                reservation.setReservationId(rs.getInt("Reservation_ID"));
                // Récupérer la salle, l'enseignement et l'enseignant
                SalleDAO salleDAO = new SalleDAO(connection);
                Salle salle = salleDAO.findById(rs.getString("Batiment"), rs.getString("Numero_Salle"));
                reservation.setSalle(salle);
                EnseignementDAO enseignementDAO = new EnseignementDAO(connection);
                Enseignement enseignement = enseignementDAO.findById(rs.getInt("Enseignement_ID"));
                reservation.setEnseignement(enseignement);
                EnseignantDAO enseignantDAO = new EnseignantDAO(connection);
                Enseignant enseignant = enseignantDAO.findById(rs.getInt("Enseignant_ID"));
                reservation.setEnseignant(enseignant);
                reservation.setDateResa(rs.getDate("Date_Resa"));
                reservation.setHeureDebut(rs.getString("Heure_Debut"));
                reservation.setHeureFin(rs.getString("Heure_Fin"));
                reservation.setNombreHeures(rs.getInt("Nombre_Heures"));
                reservations.add(reservation);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
        return reservations;
    }

    public void save(Reservation reservation) throws SQLException {
        String sql = "INSERT INTO Reservation (Batiment, Numero_Salle, Enseignement_ID, Master_ID, Enseignant_ID, Date_Resa, Heure_Debut, Heure_Fin, Nombre_Heures) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = null;
        ResultSet generatedKeys = null;
        try {
            ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, reservation.getSalle().getBatiment());
            ps.setString(2, reservation.getSalle().getNumeroSalle());
            ps.setInt(3, reservation.getEnseignement().getEnseignementId());
            ps.setInt(4, reservation.getEnseignement().getMaster().getMasterId());
            ps.setInt(5, reservation.getEnseignant().getEnseignantId());
            ps.setDate(6, new java.sql.Date(reservation.getDateResa().getTime()));
            ps.setString(7, reservation.getHeureDebut());
            ps.setString(8, reservation.getHeureFin());
            ps.setInt(9, reservation.getNombreHeures());
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    reservation.setReservationId(generatedKeys.getInt(1));
                }
            }
            connection.commit();
            System.out.println("Reservation saved successfully with ID: " + reservation.getReservationId());
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (ps != null) ps.close();
        }
    }

    public void update(Reservation reservation) throws SQLException {
        String sql = "UPDATE Reservation SET Batiment = ?, Numero_Salle = ?, Enseignement_ID = ?, Master_ID = ?, Enseignant_ID = ?, Date_Resa = ?, Heure_Debut = ?, Heure_Fin = ?, Nombre_Heures = ? WHERE Reservation_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, reservation.getSalle().getBatiment());
            ps.setString(2, reservation.getSalle().getNumeroSalle());
            ps.setInt(3, reservation.getEnseignement().getEnseignementId());
            ps.setInt(4, reservation.getEnseignement().getMaster().getMasterId());
            ps.setInt(5, reservation.getEnseignant().getEnseignantId());
            ps.setDate(6, new java.sql.Date(reservation.getDateResa().getTime()));
            ps.setString(7, reservation.getHeureDebut());
            ps.setString(8, reservation.getHeureFin());
            ps.setInt(9, reservation.getNombreHeures());
            ps.setInt(10, reservation.getReservationId());
            int rowsUpdated = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsUpdated + " Reservation(s) updated successfully");
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Reservation WHERE Reservation_ID = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            connection.commit();
            System.out.println(rowsDeleted + " Reservation(s) deleted successfully");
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
