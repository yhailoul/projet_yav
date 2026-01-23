package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class UtilisateurRepositorySql implements UtilisateurRepository {

    JdbcTemplate jdbcTemplate;
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public UtilisateurRepositorySql(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        super();
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public void creerCompte(Utilisateur utilisateur) {
        //creation d'un id
        GeneratedKeyHolder key = new GeneratedKeyHolder();
        String sql = "insert into utilisateur (pseudo, nom,prenom, email, telephone,rue, code_postal,ville, mot_de_passe, credit, administrateur, actif) values (:pseudo, :nom, :prenom, :email, :telephone, :rue, :code_postal, :ville, :mot_de_passe, :credit, :administrateur, :actif)";
        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(utilisateur);

        namedParameterJdbcTemplate.update(sql, map, key);

        //si la key a une valeur, cette valeur sera ajoutée à la creation de l'utilisateur.
        if (key.getKey() != null) {
            utilisateur.setId_utilisateur(key.getKey().longValue());
        }
    }

        @Override
        //fait la même chose que dans getbyId()
    public  Utilisateur seConnecter(String pseudo, String mot_de_passe) {
        String sql = "select *  from utilisateur where pseudo =:pseudo and mot_de_passe=:mot_de_passe";
        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("pseudo",pseudo);
        map.addValue("mot_de_passe", mot_de_passe);
        Utilisateur user = namedParameterJdbcTemplate.queryForObject(sql, map, new BeanPropertyRowMapper<>(Utilisateur.class));

        return user;
    }

    @Override
    public void miseAJourDuCompte() {

    }

    @Override
    public void changementMDP() {

    }

    @Override
    public void deleteCompte(long id) {

    }
}
