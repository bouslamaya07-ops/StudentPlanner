package ma.est.studentplanner.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ma.est.studentplanner.dao.RelationParentEtudiantDAO;
import ma.est.studentplanner.model.RelationParentEtudiant;
import ma.est.studentplanner.util.DBConnection;

public class RelationParentEtudiantDAOImpl implements RelationParentEtudiantDAO {

    @Override
    public void ajouter(RelationParentEtudiant relation) {

        String sql = "INSERT INTO RELATION_PARENT_ETUDIANT "
                   + "(id_parent, id_etudiant) VALUES (?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, relation.getIdParent());
            ps.setInt(2, relation.getIdEtudiant());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout de la relation", e);
        }
    }

    @Override
    public RelationParentEtudiant getByEtudiant(int idEtudiant) {

        String sql = "SELECT * FROM RELATION_PARENT_ETUDIANT WHERE id_etudiant=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idEtudiant);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    RelationParentEtudiant relation = new RelationParentEtudiant();

                    relation.setIdRelation(rs.getInt("id_relation"));
                    relation.setIdParent(rs.getInt("id_parent"));
                    relation.setIdEtudiant(rs.getInt("id_etudiant"));

                    return relation;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération", e);
        }

        return null;
    }

    @Override
    public List<RelationParentEtudiant> getAllByParent(int idParent) {

        List<RelationParentEtudiant> liste = new ArrayList<>();

        String sql = "SELECT * FROM RELATION_PARENT_ETUDIANT WHERE id_parent = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idParent);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    RelationParentEtudiant relation =
                            new RelationParentEtudiant();

                    relation.setIdRelation(rs.getInt("id_relation"));
                    relation.setIdParent(rs.getInt("id_parent"));
                    relation.setIdEtudiant(rs.getInt("id_etudiant"));

                    liste.add(relation);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return liste;
    }

    @Override
    public void supprimer(int id) {

        String sql = "DELETE FROM RELATION_PARENT_ETUDIANT WHERE id_relation=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression", e);
        }
    }
}