package ma.est.studentplanner.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ma.est.studentplanner.dao.ActiviteDAO;
import ma.est.studentplanner.model.Activite;
import ma.est.studentplanner.util.DBConnection;

public class ActiviteDAOImpl implements ActiviteDAO {

    @Override
    public void ajouter(Activite activite) {
        String sql = "INSERT INTO ACTIVITE "
                + "(titre, description, type, date_limite, priorite, statut, id_matiere, id_etudiant) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, activite.getTitre());
            ps.setString(2, activite.getDescription());
            ps.setString(3, activite.getType());
            ps.setDate(4, activite.getDateLimite());
            ps.setString(5, activite.getPriorite());
            ps.setString(6, activite.getStatut());
            ps.setInt(7, activite.getIdMatiere());
            ps.setInt(8, activite.getIdEtudiant());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void modifier(Activite activite) {
        String sql = "UPDATE ACTIVITE SET titre=?, description=?, type=?, "
                + "date_limite=?, priorite=?, statut=?, id_matiere=? "
                + "WHERE id_activite=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, activite.getTitre());
            ps.setString(2, activite.getDescription());
            ps.setString(3, activite.getType());
            ps.setDate(4, activite.getDateLimite());
            ps.setString(5, activite.getPriorite());
            ps.setString(6, activite.getStatut());
            ps.setInt(7, activite.getIdMatiere());
            ps.setInt(8, activite.getIdActivite());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void supprimer(int id) {
        String sql = "DELETE FROM ACTIVITE WHERE id_activite=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Activite getById(int id) {
        String sql = "SELECT * FROM ACTIVITE WHERE id_activite=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return remplirActivite(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public List<Activite> getAll() {
        List<Activite> liste = new ArrayList<>();

        String sql = "SELECT * FROM ACTIVITE";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(remplirActivite(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return liste;
    }

    @Override
    public List<Activite> rechercher(int idEtudiant, String titre, String type) {
        List<Activite> liste = new ArrayList<>();

        String sql = "SELECT * FROM ACTIVITE "
                + "WHERE id_etudiant = ? "
                + "AND (? = '' OR titre LIKE ?) "
                + "AND (? = '' OR type = ?) "
                + "ORDER BY date_limite";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idEtudiant);
            ps.setString(2, titre);
            ps.setString(3, "%" + titre + "%");
            ps.setString(4, type);
            ps.setString(5, type);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(remplirActivite(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return liste;
    }

    private Activite remplirActivite(ResultSet rs) throws SQLException {
        Activite activite = new Activite();

        activite.setIdActivite(rs.getInt("id_activite"));
        activite.setTitre(rs.getString("titre"));
        activite.setDescription(rs.getString("description"));
        activite.setType(rs.getString("type"));
        activite.setDateLimite(rs.getDate("date_limite"));
        activite.setPriorite(rs.getString("priorite"));
        activite.setStatut(rs.getString("statut"));
        activite.setIdMatiere(rs.getInt("id_matiere"));
        activite.setIdEtudiant(rs.getInt("id_etudiant"));

        return activite;
    }
}