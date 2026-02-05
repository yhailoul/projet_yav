package fr.eni.projetyav.dal.rowMapper;

import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UtilisateurRowMapper implements RowMapper<Utilisateur> {
    @Override
    public Utilisateur mapRow(ResultSet rs, int rowNum) throws SQLException {
        Utilisateur user = new Utilisateur();
        user.setId_utilisateur(rs.getLong("id_utilisateur"));
        user.setPseudo(rs.getString("pseudo"));
        user.setNom(rs.getString("nom"));
        user.setPrenom(rs.getString("prenom"));
        user.setEmail(rs.getString("email"));
        user.setTelephone(rs.getString("telephone"));
        user.setRue(rs.getString("rue"));
        user.setCodePostal(rs.getLong("code_postal"));
        user.setVille(rs.getString("ville"));
        user.setPassword(rs.getString("mot_de_passe"));
        user.setCredit(rs.getLong("credit"));
        user.setAdministrateur(rs.getString("administrateur"));
        user.setActif(rs.getBoolean("actif"));


        return user;
    }
}
