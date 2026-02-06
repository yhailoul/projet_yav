package fr.eni.projetyav.dal;


import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.dal.rowMapper.ArticleVenduRowMapper;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Repository

public class ArticleVenduRepositorySql implements  ArticleVenduRepository{

    JdbcTemplate jdbcTemplate;
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public ArticleVenduRepositorySql(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    //VOIR LES ARTICLES EN TANT QUE NON CONNECTE
    //VOIR TOUTES VENTES EN COURS PEU IMPORTE LA DATE
    @Override
    public List<ArticleVendu> voirArticleVendu() {
        String sql = """
        select a.*, c.libelle, u.pseudo
        from article_vendu a
        JOIN categorie c ON a.id_categorie = c.id_categorie
        JOIN utilisateur u ON a.id_utilisateur = u.id_utilisateur;
""";
        //on ajoute le beanPropertyRowMapper pour gérer la liste des objets
        //lancement de la requête de récupérer de la liste d'articleVendu qui est passé en retour
        return jdbcTemplate.query(sql, new ArticleVenduRowMapper());
    }

    //TROUVER UN ARTICLE PRECIS SELON SON ID
    @Override
    public ArticleVendu chercherArticleVendu(long id) {

        String sql = """
      select
           a.id_article,
           a.nom_article,
           a.description,
           a.date_debut_encheres,
           a.date_fin_enchere,
           a.mise_a_prix,
           a.prix_vente,
           a.etat_vente,
           a.id_utilisateur,
           a.id_categorie,
           c.libelle,
           u.pseudo
       from article_vendu a
       left join utilisateur u on a.id_utilisateur = u.id_utilisateur
       left join categorie c on a.id_categorie = c.id_categorie
       where a.id_article = :id_article
        """;

        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("id_article", id);


        try {
            return namedParameterJdbcTemplate.queryForObject(sql, map,
                    new ArticleVenduRowMapper());
        }
        catch(EmptyResultDataAccessException e) {
            //il n'y a pas d'astronaute pour cette id
            return null;
        }
    }

    //TOUTES VENTES EN COURS
    public List<ArticleVendu> chercherVenteEnCours(){
        String sql= """
        SELECT
        e.id_article,
        e.id_enchere,
                a.nom_article,
                a.description,
                a.date_debut_encheres,
                a.date_fin_enchere,
                u.id_utilisateur,
                u.pseudo,
                c.id_categorie,
                c.libelle,
                a.mise_a_prix,
                a.prix_vente,
        a.etat_vente
        FROM article_vendu a
        LEFT JOIN enchere e ON e.id_article = a.id_article
        LEFT JOIN utilisateur u ON a.id_utilisateur = u.id_utilisateur
        JOIN categorie c ON a.id_categorie = c.id_categorie
        WHERE a.date_debut_encheres <= GETDATE()
            AND a.date_fin_enchere > GETDATE()  
         """;
        // Exécute la requête correctement avec le RowMapper
        List<ArticleVendu> venteEnCours = jdbcTemplate.query(sql, new ArticleVenduRowMapper());

        return venteEnCours;
    }

    // TROUVER UN ARTICLE SELON SON NOM
    @Override
    public List<ArticleVendu> chercherArticleVenduNom(String nomArticle) {
        String sql = """
    SELECT
        e.id_article,
        e.id_enchere,
        a.nom_article,
        a.description,
        a.date_debut_encheres,
        a.date_fin_enchere,
        u.id_utilisateur,
        u.pseudo,
        c.id_categorie,
        c.libelle,
        a.mise_a_prix,
        a.prix_vente,
        a.etat_vente
    FROM article_vendu a
    LEFT JOIN enchere e ON e.id_article = a.id_article
    LEFT JOIN utilisateur u ON a.id_utilisateur = u.id_utilisateur
    JOIN categorie c ON a.id_categorie = c.id_categorie
    WHERE a.nom_article LIKE :nomArticle
      AND a.date_debut_encheres <= GETDATE()
    AND a.date_fin_enchere >= GETDATE() 
""";

        Map<String, Object> params = new HashMap<>();
        params.put("nomArticle", "%" + nomArticle + "%"); // <-- important, % autour de la valeur

        return namedParameterJdbcTemplate.query(sql, params, new ArticleVenduRowMapper());


    }

    //TOUTES VENTES PEU IMPORTE LA DATE
    @Override
    public List<ArticleVendu> chercherArticleVenduCategorie(Integer id_categorie) {
        String sql = """
                  SELECT
                             a.id_article,
                         e.id_enchere,
                         a.nom_article,
                         a.description,
                         a.date_debut_encheres,
                         a.date_fin_enchere,
                         u.id_utilisateur,
                         u.pseudo,
                         c.id_categorie,
                         c.libelle,
                         a.mise_a_prix,
                         a.prix_vente,
                         a.etat_vente
                             FROM article_vendu a
                             LEFT JOIN enchere e ON e.id_article =
                a.id_article
             LEFT JOIN utilisateur u ON a.
                id_utilisateur = u.id_utilisateur
             JOIN
                categorie c ON a.id_categorie = c.id_categorie
             WHERE a.id_categorie =:id_categorie
          
                """;


        Map<String, Object> params = new HashMap<>();
        params.put("id_categorie", id_categorie);

        return namedParameterJdbcTemplate.query(sql, params, new ArticleVenduRowMapper());


    }

    //VUE SELON UTILISATEUR CONNECTE
    //SEUL L'UTILISATEUR PEUT AVOIR ACCES A SES VENTES EN COURS DEPUIS SON COMPTE
    public List<ArticleVendu> mesVentePassee(long id_utilisateur){
        String sql = """ 
    SELECT
        a.id_article,
        e.id_enchere,
        a.nom_article,
        a.description,
        a.date_debut_encheres,
        a.date_fin_enchere,
        u.id_utilisateur,
        u.pseudo,
        c.id_categorie,
        c.libelle,
        a.mise_a_prix,
        a.prix_vente,
        a.etat_vente
    FROM article_vendu a
    LEFT JOIN enchere e ON e.id_article = a.id_article
    LEFT JOIN categorie c ON a.id_categorie = c.id_categorie
    LEFT JOIN utilisateur u ON a.id_utilisateur = u.id_utilisateur
    WHERE a.id_utilisateur = ?
      AND a.date_fin_enchere < GETDATE()    
    """;

        return jdbcTemplate.query(sql, new ArticleVenduRowMapper(), id_utilisateur);
    }

    public List<ArticleVendu> mesVenteEnCours(long id_utilisateur){
        
               String sql = """
        SELECT
        a.id_article,
                e.id_enchere,
                a.nom_article,
                a.description,
                a.date_debut_encheres,
                a.date_fin_enchere,
                u.id_utilisateur,
                u.pseudo,
                c.id_categorie,
                c.libelle,
                a.mise_a_prix,
                a.prix_vente,
                a.etat_vente
        FROM article_vendu a
        LEFT JOIN enchere e ON e.id_article = a.id_article
        LEFT JOIN categorie c ON a.id_categorie = c.id_categorie
        LEFT JOIN utilisateur u ON a.id_utilisateur = u.id_utilisateur
        WHERE a.id_utilisateur = ?
                AND a.date_debut_encheres <= GETDATE()
        AND a.date_fin_enchere >= GETDATE();
        """;


        return jdbcTemplate.query(sql, new ArticleVenduRowMapper(), id_utilisateur);

    }


    public List<ArticleVendu> mesVenteFuture(long id_utilisateur){
        String sql = """ 
    SELECT
        a.id_article,
        e.id_enchere,
        a.nom_article,
        a.description,
        a.date_debut_encheres,
        a.date_fin_enchere,
        u.id_utilisateur,
        u.pseudo,
        c.id_categorie,
        c.libelle,
        a.mise_a_prix,
        a.prix_vente,
        a.etat_vente
    FROM article_vendu a
    LEFT JOIN enchere e ON e.id_article = a.id_article
    LEFT JOIN categorie c ON a.id_categorie = c.id_categorie
    LEFT JOIN utilisateur u ON a.id_utilisateur = u.id_utilisateur
    WHERE a.id_utilisateur = ?
      AND a.date_debut_encheres > GETDATE()  
    """;

        return jdbcTemplate.query(sql, new ArticleVenduRowMapper(), id_utilisateur);

    }

    public List<ArticleVendu> toutesMesVentes (long id){
        String sql= """ 
        SELECT
            a.id_article,
            e.id_enchere,
            a.nom_article,
            a.description,
            a.date_debut_encheres,
            a.date_fin_enchere,
            u.id_utilisateur,
            u.pseudo,
            c.id_categorie,
            c.libelle,
            a.mise_a_prix,
            a.prix_vente,
            a.etat_vente
        FROM article_vendu a
                 LEFT JOIN enchere e ON e.id_article = a.id_article
                 LEFT JOIN categorie c ON a.id_categorie = c.id_categorie
                 LEFT JOIN utilisateur u ON a.id_utilisateur = u.id_utilisateur
        WHERE a.id_utilisateur =:id_utilisateur
         """;
        // Exécute la requête correctement avec le RowMapper
        List<ArticleVendu> toutesMesVentes = jdbcTemplate.query(sql, new ArticleVenduRowMapper());

        return toutesMesVentes;
    }



//CRUD SANS LE R CAR ILS SONT DEJA AU DESSUS - CREATE / UPDATE/ DELETE
    //CREATE
    @Override
    public void ajouterArticleVendu(ArticleVendu articleVendu) {
        //création de l'élément qui permet de récupérer l'id
        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();

        String sql = "insert into article_vendu(nom_article, description, date_debut_encheres, date_fin_enchere, mise_a_prix, id_categorie, id_utilisateur)"+
        "values(:nomArticle, :description, :dateDebutEnchere, :dateFinEnchere, :miseAPrix, :id_categorie, :id_utilisateur)";


// IL FAUT QUE LA DATE DE DEBUT SOIT ANTERIEURE A LA DATE DE FIN DC AJOUT D'UNE CONTRAINTE DANS article_vendu
        //à utiliser lorsque les noms de la table et de la bo sont identiques
        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(articleVendu);

        //je passe le keyholder à la requête pour récupérer l'id
        namedParameterJdbcTemplate.update(sql, map, keyHolder);

        //récupération de l'id qui vient d'être créé
        long id = keyHolder.getKey().longValue();

        //associe la clé à l'objet passé en paramètre pour le réutiliser ensuite
        articleVendu.setId_article(id);

    }

    @Override
    public void modifArticleVendu(ArticleVendu articleVendu) {
    String sql =  """
update article_vendu
    set nom_article =:nomArticle , description =:description, date_debut_encheres=:dateDebutEnchere , date_fin_enchere=:dateFinEnchere, mise_a_prix=:miseAPrix, id_categorie=:id_categorie

   where id_article=:id_article
                """;
    //utilisation de l'objet articleVendu pour gérer l'association entre les parametrs de la
    //requête et les valeurs à utiliser
        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(articleVendu);

        //lancement de la requête
        namedParameterJdbcTemplate.update(sql, map);
    }

    @Override
    public void supprimerArticleVendu(long id) {
    String sql ="delete from article_vendu where id_article=:id_article";

    //impossible d'utiliser BeanPropertySqlParameterSource s'il n'y a pas d'objet
        MapSqlParameterSource map= new MapSqlParameterSource();
        map.addValue("id_article", id);

        //lancement de la requête
        namedParameterJdbcTemplate.update(sql, map);
    }
}
