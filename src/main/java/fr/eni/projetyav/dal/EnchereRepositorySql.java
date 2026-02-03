package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.rowMapper.EnchereRowMapper;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Profile("dev")
@Primary
@Repository
public class EnchereRepositorySql implements EnchereRepository {

    JdbcTemplate jdbcTemplate;
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public EnchereRepositorySql(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        super();
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    //LES FONCTIONS SONT A IMPLEMENTER CORRECTEMENT ;)

    //    //JE SAIS PAS SI LES FONCTIONS ONT LEUR PLACE ICI OU DANS BLL IMPL
    public void proposerEnchere(long id_enchere, Utilisateur utilisateur, long montantEnchere) {
        //propose prix en point > prix actuel ET si comptepoints ne finit pas dans le négatif
        //if encheres possible { crédit débité au montant proposé}
        //AND meilleur encherisseur/utilisateur précédent re-crédité de sa derniere proposition

        //double nouvelleProposition;
        //double propositionActuelle;
        // if (nouvelleProposition > propositionActuelle) AND (nouvelleProposition <= utilisateur.getCredit()){
        //utilisateur.getCredit()= utilisateur.getCredit() - nouvelleProposition;
//        propositionActuelle.getUtilisateur()

    }
// SA NE SERT A RIEN DE VOIR TOUTES LES ENCHERES SUR UN ARTICLE
//    @Override
//    public List<Enchere> voirToutesLesEncheres() {
//    String sql= " select * from enchere;";
//String sql= """
//select e.id_enchere, e.montant_enchere, e.date_enchere , e.id_article
//from enchere left join [article_vendu] on [article_vendu].id_article = enchere.id_article;
//""";
//
//        String sql = """
//
//                SELECT e.id_enchere, e.date_enchere, e.montant_enchere,
//                a.id_article, a.nom_article, a.description, a.date_debut_encheres, a.date_fin_enchere,
//                u.id_utilisateur, u.pseudo,
//                c.id_categorie, c.libelle AS libelle
//        FROM enchere e
//        JOIN article_vendu a ON e.id_article = a.id_article
//        JOIN utilisateur u ON e.id_utilisateur = u.id_utilisateur
//        JOIN categorie c ON a.id_categorie = c.id_categorie;""";
//        List<Enchere> list = jdbcTemplate.query(sql, new EnchereRowMapper());
//  return list;
//}

    // MAL FORMULE, IL FAUT VOIR LES VENTES EN COURS, PAS LES ENCHERES
//    @Override
//    public List<Enchere> listeEncheresEnCours() {
//        String sql = """
//        SELECT
//            e.id_enchere,
//            e.date_enchere,
//            e.montant_enchere,
//            a.id_article,
//            a.nom_article,
//            a.description,
//            a.date_debut_encheres,
//            a.date_fin_enchere,
//            u.id_utilisateur,
//            u.pseudo,
//            c.id_categorie,
//            c.libelle
//        FROM article_vendu a
//        LEFT JOIN enchere e ON e.id_article = a.id_article
//        LEFT JOIN utilisateur u ON e.id_utilisateur = u.id_utilisateur
//        JOIN categorie c ON a.id_categorie = c.id_categorie
//        WHERE a.date_fin_enchere > GETDATE()
//    """;
//
//        // Exécute la requête correctement avec le RowMapper
//        List<Enchere> enchereEnCours = jdbcTemplate.query(sql, new EnchereRowMapper());
//
//        // Debug : affiche dans la console
//        enchereEnCours.forEach(e -> {
//            System.out.println("Enchere: " + e.getId_enchere() +
//                    " Article: " + (e.getArticleVendu() != null ? e.getArticleVendu().getNomArticle() : "null") +
//                    " Utilisateur: " + (e.getUtilisateur() != null ? e.getUtilisateur().getPseudo() : "null"));
//        });
//
//        return enchereEnCours;
//    }



@Override
public void creerEnchere(Enchere enchere) {
  //l'enchere doit se créer dès la mise en ligne de l'article
  //deux enchères ne doivent pas avoir le même id article
  //la date ne doit pas être antérieure à la date du jour

}

@Override
public Enchere trouverEnchereParId(long id) {
  return null;
}

@Override
public void modifEnchere(Enchere enchere) {

}

@Override
public void supprimerEnchere(long id) {

}


}
