package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Retrait;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Profile("dev")
@Repository
public class RetraitRepositorySql implements  RetraitRepository{
    //  JdbcTemplate
    JdbcTemplate jdbcTemplate;
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    // Injection du template JDBC et namme paramete
    public RetraitRepositorySql(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public void ajouterRetrait(Retrait retrait) {
        String sql = "insert into Retrait (rue, code_postal, ville, id_retrait) " +
                "values (:rue, :codePostal, :ville, :id_retrait)";

        // Mappage des prpriete objet vers les param SQL
        BeanPropertySqlParameterSource params = new BeanPropertySqlParameterSource(retrait);
        // excuter la requete sql apres
        namedParameterJdbcTemplate.update(sql, params);
    }

    @Override
    public Retrait getRetraitById(long id) {
        // requete sql pour recuperer retrait par son id
        String sql = "select * from retrait where id_retrait = :id";


        // comm on a juste un long et pas un objet complet, on va creer le parametre a la main
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", id);

        try {
            // on exucute BeanPropertyRowMapper qui va transformer la ligne sql en obje
            return namedParameterJdbcTemplate.queryForObject(sql, params,
                    new BeanPropertyRowMapper<>(Retrait.class)
            );
        } catch (EmptyResultDataAccessException Exception) {
            // si l'id n'existe pas Spring lance une erreur.
            // on renvois null au lieu de faire planter le site
            return null;
        }
    }
}

