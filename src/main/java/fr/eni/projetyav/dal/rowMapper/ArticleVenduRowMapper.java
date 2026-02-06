package fr.eni.projetyav.dal.rowMapper;

import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

//TRANSFORME SQL EN OBJET JAVA
public class ArticleVenduRowMapper implements RowMapper<ArticleVendu> {

    @Override
    public ArticleVendu mapRow(ResultSet rs, int rowNum) throws SQLException {
        ArticleVendu articleVendu = new ArticleVendu();
        //CREER OBJET VIDE POUR LES REMPLIR ENSUITE AVEC LES CHAMPS DE LA BD

        // --- Champs de l'article ---
        articleVendu.setId_article(rs.getLong("id_article"));
        articleVendu.setNomArticle(rs.getString("nom_article"));
        articleVendu.setDescription(rs.getString("description"));

        LocalDate dateDebutEnchere = rs.getDate("date_debut_encheres") != null ?
                rs.getDate("date_debut_encheres").toLocalDate() : null;
        articleVendu.setDateDebutEnchere(dateDebutEnchere);
        //SI PAS DE VERIF DE DATE EXISTANTE --> NULLPOINTEREXCEPTION
        //? POUR EVITER CRASH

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
        //ASSIGNER OBJET A LA CATEGORIE
        articleVendu.setCategorie(categorie);

        // --- Objet Utilisateur ---
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setId_utilisateur(rs.getLong("id_utilisateur"));
        utilisateur.setPseudo(rs.getString("pseudo"));
        //ASSIGNER OBJET A L'UTILISATEUR
        articleVendu.setUtilisateur(utilisateur);

        //RETOURNE L'OBJET AVEC SES CHAMPS REMPLIS
        return articleVendu;
    }
}
