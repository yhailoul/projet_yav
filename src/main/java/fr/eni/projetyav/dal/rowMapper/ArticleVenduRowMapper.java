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
        articleVendu.setNomArticle(rs.getString("nom_article"));
        articleVendu.setDescription(rs.getString("description"));
        LocalDate dateDebutEnchere = rs.getDate("date_debut_encheres") != null ?
                rs.getDate("date_debut_encheres").toLocalDate() : null;
        articleVendu.setDateDebutEnchere(dateDebutEnchere);
        LocalDate dateFinEnchere = rs.getDate("date_fin_enchere") != null ?
                rs.getDate("date_fin_enchere").toLocalDate() : null;
        articleVendu.setDateFinEnchere(dateFinEnchere);
        articleVendu.setMiseAPrix(rs.getLong("miseAPrix"));
        articleVendu.setPrixVente(rs.getLong("prixVente"));
        articleVendu.setEtatVente(rs.getBoolean("etatVente"));
        articleVendu.setId_utilisateur(rs.getLong("id_utilisateur"));
        articleVendu.setId_categorie(rs.getLong("id_categorie"));

        return articleVendu;
    }


}
