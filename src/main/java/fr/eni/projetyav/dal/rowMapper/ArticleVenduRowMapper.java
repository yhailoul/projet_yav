package fr.eni.projetyav.dal.rowMapper;

import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;


public class ArticleVenduRowMapper implements RowMapper<ArticleVendu> {

    @Override
    public ArticleVendu mapRow(ResultSet rs, int rowNum) throws SQLException {
        ArticleVendu articleVendu = new ArticleVendu();
//
//        articleVendu.setId_article(rs.getLong("id_article"));
//        articleVendu.setNomArticle(rs.getString("nom_article"));
//        articleVendu.setDescription(rs.getString("description"));
//        LocalDate dateDebutEnchere = rs.getDate("date_debut_encheres") != null ?
//                rs.getDate("date_debut_encheres").toLocalDate() : null;
//        articleVendu.setDateDebutEnchere(dateDebutEnchere);
//        LocalDate dateFinEnchere = rs.getDate("date_fin_enchere") != null ?
//                rs.getDate("date_fin_enchere").toLocalDate() : null;
//        articleVendu.setDateFinEnchere(dateFinEnchere);
//        articleVendu.setMiseAPrix(rs.getLong("mise_a_prix"));
//        articleVendu.setPrixVente(rs.getLong("prix_vente"));
//        articleVendu.setEtatVente(rs.getBoolean("etat_vente"));
//        articleVendu.setId_utilisateur(rs.getLong("id_utilisateur"));
//        articleVendu.setId_categorie(rs.getLong("id_categorie"));
//
//        //
//        Categorie categorie = new Categorie();
//        categorie.setId_categorie(rs.getLong("id_categorie"));
//        categorie.setLibelle(rs.getString("libelle"));
//
//        //
//        Utilisateur utilisateur = new Utilisateur();
//        utilisateur.setId_utilisateur(rs.getLong("id_utilisateur"));
//        utilisateur.setPseudo(rs.getString("pseudo"));
//        articleVendu.setUtilisateur(utilisateur);
//
//        //
//        Enchere enchere = new Enchere();
//        enchere.setId_utilisateur(rs.getLong("id_enchere"));
//        enchere.setId_utilisateur(rs.getLong("id_article"));
//        enchere.setId_utilisateur(rs.getLong("id_utilisateur"));
//        enchere.setMontantEnchere(rs.getLong("montant_enchere"));
//        LocalDate dateEnchere = rs.getDate("date_enchere") !=null?
//                rs.getDate("date_enchere").toLocalDate() : null;
//        enchere.setDateEnchere(dateEnchere);
//
//
//
//        return articleVendu;

//    }

        // --- Champs de l'article ---
        articleVendu.setId_article(rs.getLong("id_article"));
        articleVendu.setNomArticle(rs.getString("nom_article"));
        articleVendu.setDescription(rs.getString("description"));

        LocalDate dateDebutEnchere = rs.getDate("date_debut_encheres") != null ?
                rs.getDate("date_debut_encheres").toLocalDate() : null;
        articleVendu.setDateDebutEnchere(dateDebutEnchere);

        LocalDate dateFinEnchere = rs.getDate("date_fin_enchere") != null ?
                rs.getDate("date_fin_enchere").toLocalDate() : null;
        articleVendu.setDateFinEnchere(dateFinEnchere);

        articleVendu.setMiseAPrix(rs.getLong("mise_a_prix"));
        articleVendu.setPrixVente(rs.getLong("prix_vente"));
        articleVendu.setEtatVente(rs.getBoolean("etat_vente"));
        articleVendu.setId_utilisateur(rs.getLong("id_utilisateur"));
        articleVendu.setId_categorie(rs.getLong("id_categorie"));

        // --- Objet Categorie ---
        Categorie categorie = new Categorie();
        categorie.setId_categorie(rs.getLong("id_categorie"));
        categorie.setLibelle(rs.getString("libelle"));
        articleVendu.setCategorie(categorie);

        // --- Objet Utilisateur ---
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setId_utilisateur(rs.getLong("id_utilisateur"));
        utilisateur.setPseudo(rs.getString("pseudo"));
        articleVendu.setUtilisateur(utilisateur);

        return articleVendu;
    }
}
