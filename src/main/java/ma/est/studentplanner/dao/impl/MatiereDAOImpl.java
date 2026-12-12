package ma.est.studentplanner.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ma.est.studentplanner.dao.MatiereDAO;
import ma.est.studentplanner.model.Matiere;
import ma.est.studentplanner.util.DBConnection;

public class MatiereDAOImpl implements MatiereDAO {

    @Override
    public void ajouter(Matiere matiere) {

        String sql = "INSERT INTO MATIERE (nom, description, id_etudiant) "
                   + "VALUES (?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, matiere.getNom());
            ps.setString(2, matiere.getDescription());
            ps.setInt(3, matiere.getIdEtudiant());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout de la matière", e);
        }
    }

    @Override
    public void modifier(Matiere matiere) {

        String sql = "UPDATE MATIERE SET nom=?, description=? "
                   + "WHERE id_matiere=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, matiere.getNom());
            ps.setString(2, matiere.getDescription());
            ps.setInt(3, matiere.getIdMatiere());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la modification", e);
        }
    }

    @Override
    public void supprimer(int id) {

        String sql = "DELETE FROM MATIERE WHERE id_matiere=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression", e);
        }
    }

    @Override
    public Matiere getById(int id) {

        String sql = "SELECT * FROM MATIERE WHERE id_matiere=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Matiere matiere = new Matiere();

                    matiere.setIdMatiere(rs.getInt("id_matiere"));
                    matiere.setNom(rs.getString("nom"));
                    matiere.setDescription(rs.getString("description"));
                    matiere.setIdEtudiant(rs.getInt("id_etudiant"));

                    return matiere;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération", e);
        }

        return null;
    }

    @Override
    public List<Matiere> getAllByEtudiant(int idEtudiant) {

        List<Matiere> matieres = new ArrayList<>();

        String sql = "SELECT * FROM MATIERE WHERE id_etudiant=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idEtudiant);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Matiere matiere = new Matiere();

                    matiere.setIdMatiere(rs.getInt("id_matiere"));
                    matiere.setNom(rs.getString("nom"));
                    matiere.setDescription(rs.getString("description"));
                    matiere.setIdEtudiant(rs.getInt("id_etudiant"));

                    matieres.add(matiere);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des matières", e);
        }

        return matieres;
    }
}