package fr.eni.projetyav.dal.rowMapper;

import fr.eni.projetyav.bo.ArticleVendu;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;


public class ArticleVenduRowMapper implements RowMapper<ArticleVendu> {

    @Override
    public ArticleVendu mapRow(ResultSet rs, int rowNum) throws SQLException {
        ArticleVendu articleVendu = new ArticleVendu();

        articleVendu.setId_article(rs.getLong("id"));
        articleVendu.setNomArticle(rs.getString("nomArticle"));
        articleVendu.setDescription(rs.getString("description"));
        LocalDate dateDebutEnchere = rs.getDate("dateDebutEnchere") != null ?
                rs.getDate("dateDebutEnchere").toLocalDate() : null;
        articleVendu.setDateDebutEnchere(dateDebutEnchere);
        LocalDate dateFinEnchere = rs.getDate("dateFinEnchere") != null ?
                rs.getDate("dateFinEnchere").toLocalDate() : null;
        articleVendu.setDateFinEnchere(dateFinEnchere);
        articleVendu.setMiseAPrix(rs.getLong("miseAPrix"));
        articleVendu.setPrixVente(rs.getLong("prixVente"));
        articleVendu.setEtatVente(rs.getBoolean("etatVente"));
        articleVendu.setId_utilisateur(rs.getLong("id_utilisateur"));
        articleVendu.setId_categorie(rs.getLong("id_categorie"));

        return articleVendu;
    }


}
