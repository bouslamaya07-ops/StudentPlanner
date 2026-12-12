package ma.est.studentplanner.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ma.est.studentplanner.dao.UtilisateurDAO;
import ma.est.studentplanner.model.Utilisateur;
import ma.est.studentplanner.util.DBConnection;

public class UtilisateurDAOImpl implements UtilisateurDAO {

    @Override
    public void ajouter(Utilisateur utilisateur) {

        String sql = "INSERT INTO UTILISATEUR "
                + "(nom, prenom, email, mot_de_passe, role, code_liaison) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, utilisateur.getNom());
            ps.setString(2, utilisateur.getPrenom());
            ps.setString(3, utilisateur.getEmail());
            ps.setString(4, utilisateur.getMotDePasse());
            ps.setString(5, utilisateur.getRole());
            ps.setString(6, utilisateur.getCodeLiaison());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Utilisateur getByEmail(String email) {

        String sql = "SELECT * FROM UTILISATEUR WHERE email = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return remplirUtilisateur(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public Utilisateur getById(int id) {

        String sql = "SELECT * FROM UTILISATEUR WHERE id_utilisateur = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return remplirUtilisateur(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public Utilisateur getByCodeLiaison(String codeLiaison) {

        String sql = "SELECT * FROM UTILISATEUR WHERE code_liaison = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, codeLiaison);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return remplirUtilisateur(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    private Utilisateur remplirUtilisateur(ResultSet rs) throws SQLException {

        Utilisateur utilisateur = new Utilisateur();

        utilisateur.setIdUtilisateur(rs.getInt("id_utilisateur"));
        utilisateur.setNom(rs.getString("nom"));
        utilisateur.setPrenom(rs.getString("prenom"));
        utilisateur.setEmail(rs.getString("email"));
        utilisateur.setMotDePasse(rs.getString("mot_de_passe"));
        utilisateur.setRole(rs.getString("role"));
        utilisateur.setCodeLiaison(rs.getString("code_liaison"));

        return utilisateur;
    }
}