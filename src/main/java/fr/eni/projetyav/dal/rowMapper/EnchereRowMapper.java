package fr.eni.projetyav.dal.rowMapper;

import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;


public class EnchereRowMapper implements RowMapper<Enchere> {
    @Override
    public Enchere mapRow(ResultSet rs, int rowNum) throws SQLException {
        System.out.println("=== ROWMAPPER APPELÉ ===");
        //crée l'enchère
        Enchere enchere = new Enchere();
        enchere.setId_article(rs.getLong("id_article"));
        enchere.setId_enchere(rs.getLong("id_enchere"));
        enchere.setId_utilisateur(rs.getLong("id_utilisateur"));
        enchere.setMontantEnchere(rs.getLong("montant_enchere"));
        LocalDate dateEnchere = rs.getDate("date_enchere") != null ?
                rs.getDate("date_enchere").toLocalDate() :null;
        enchere.setDateEnchere(dateEnchere);

        //
//
        Categorie categorie = new Categorie();
        categorie.setId_categorie(rs.getLong("id_categorie"));
        categorie.setLibelle(rs.getString("libelle"));

        ArticleVendu article = new ArticleVendu();
     article.setId_article(rs.getLong("id_article"));
     article.setNomArticle(rs.getString("nom_article"));
        article.setDescription(rs.getString("description"));

        LocalDate dateDebutEnchere = rs.getDate("date_debut_encheres") != null ?
                rs.getDate("date_debut_encheres").toLocalDate() :null;
        article.setDateDebutEnchere(dateDebutEnchere);

        LocalDate dateFinEnchere = rs.getDate("date_fin_enchere") != null ?
                rs.getDate("date_fin_enchere").toLocalDate() :null;
        article.setDateFinEnchere(dateFinEnchere);
     enchere.setArticleVendu(article);
     article.setCategorie(categorie);

     //assigner l'article à l'enchere
        enchere.setArticleVendu(article);


        //
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setId_utilisateur(rs.getLong("id_utilisateur"));
        utilisateur.setPseudo(rs.getString("pseudo"));
        enchere.setUtilisateur(utilisateur);


        return enchere;
    }

}
