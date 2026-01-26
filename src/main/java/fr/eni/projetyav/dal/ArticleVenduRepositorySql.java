package fr.eni.projetyav.dal;


import fr.eni.projetyav.bo.ArticleVendu;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public class ArticleVenduRepositorySql implements  ArticleVenduRepository{

    JdbcTemplate jdbcTemplate;
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public ArticleVenduRepositorySql(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public List<ArticleVendu> voirArticleVendu() {
        String sql = "select * from articleVendu";

        //on ajoute le beanPropertyRowMapper pour gérer la liste des objets
        //lancement de la requête de récupérer de la liste d'articleVendu qui est passé en retour
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ArticleVendu.class));
    }

    @Override
    public ArticleVendu chercherArticleVendu(long id) {
        return null;
    }

    @Override
    public ArticleVendu chercherArticleVenduNom(String nomArticle) {
        return null;
    }

    @Override
    public void ajouterArticleVendu(ArticleVendu articleVendu) {
        //création de l'élément qui permet de récupérer l'id
        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();

        String sql = "insert into articlevendu(nom, description, dateDebutEnchere, dateFinEnchere, miseAPrix, categorie)"+
        "values(:nom, :description, :dateDebutEnchere, :dateFinEnchere, :miseAPrix, :categorie)";

        //à utiliser lorsque les noms de la table et de la bo sont identiques
        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(articleVendu);

        //je passe le keyholder à la requête pour récupérer l'id
        namedParameterJdbcTemplate.update(sql, map, keyHolder);

        //récupération de l'id qui vient d'être créé
        long id = keyHolder.getKey().longValue();

        //associe la clé à l'objet passé en paramètre
        articleVendu.setId_article(id);

    }

    @Override
    public void modifArticleVendu(ArticleVendu articleVendu) {
    String sql = "update articleVendu set nom=:nom, description=:description, dateDebutEnchere=:dateDebutEnchere, miseAPrix=:MiseAPrix, categorie=:categorie" +
    "where id=:id";
    //utilisation de l'objet articleVendu pour gérer l'association entre les parametrs de la
    //requête et les valeurs à utiliser
        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(articleVendu);

        //lancement de la requête
        namedParameterJdbcTemplate.update(sql, map);
    }

    @Override
    public void supprimerArticleVendu(long id) {
    String sql ="delete from articleVendu where id=:id";

    //impossible d'utiliser BeanPropertySqlParameterSource s'il n'y a pas d'objet
        MapSqlParameterSource map= new MapSqlParameterSource();
        map.addValue("id", id);

        //lancement de la requête
        namedParameterJdbcTemplate.update(sql, map);
    }
}
