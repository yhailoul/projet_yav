package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Categorie;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public class CategorieRepositorySql implements CategorieRepository {

    JdbcTemplate jdbcTemplate;
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public CategorieRepositorySql(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate){
        super();
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public void ajouterCategorie(Categorie categorie) {
        GeneratedKeyHolder key = new GeneratedKeyHolder();

        String sql = "insert into categorie(libelle) values"
                + "(:libelle);";

        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(categorie);

        namedParameterJdbcTemplate.update(sql, map, key);

        if(key.getKey() !=null){
            categorie.setId_categorie(key.getKey().longValue());
        }
    }

    @Override
    public void modifCategorie(Categorie categorie) {
        String sql= "update categorie set libelle=:libelle where id=:id;";

        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(categorie);

        namedParameterJdbcTemplate.update(sql, map);
    }

    @Override
    public void supprimerCategorie(long id) {
        String sql ="delete from categorie where id=:id;";

        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("id_categorie", id);

        namedParameterJdbcTemplate.update(sql, map);
    }

    @Override
    public Categorie trouverCategorieParId(long id) {

        String sql = "select * from categorie where id_categorie =:id_categorie";

        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("id_categorie", id);

        try {
            return namedParameterJdbcTemplate.queryForObject(sql, map,
                    new BeanPropertyRowMapper<>(Categorie.class));
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public List<Categorie> voirLesCategories() {
            String sql = "select * from categorie;";

         List<Categorie> list = jdbcTemplate.query(sql,
                 new BeanPropertyRowMapper<>(Categorie.class));
         return list;
    }
}
