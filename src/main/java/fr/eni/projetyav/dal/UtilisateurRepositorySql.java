package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UtilisateurRepositorySql implements UtilisateurRepository {

    @Autowired
    PasswordEncoder passwordEncoder;

    JdbcTemplate jdbcTemplate;
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public UtilisateurRepositorySql(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        super();
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public boolean notUniquePseudoAndEmail (String pseudo, String email){
        String sql= "SELECT COUNT(*) FROM utilisateur WHERE pseudo =:pseudo and email=:email";
        Integer count = jdbcTemplate.queryForObject(sql, new Object[]{pseudo}, Integer.class);
        return count != null && count > 0;
    }

    @Override
    public void creerCompte(Utilisateur utilisateur) {

        if (notUniquePseudoAndEmail(utilisateur.getPseudo(), utilisateur.getEmail())) {
            throw new IllegalArgumentException("Le pseudo est déjà pris. Choisissez-en un autre.");
        }

        //creation d'un id
        GeneratedKeyHolder key = new GeneratedKeyHolder();
        //hashage mot de passe avant de le mettre dans la BDD
        utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
                /*mot_de_passe=:motDePasse (pour avoir le getter plus facilement
                  même chose pour code_postal=:codePostal*/
        String sql = "insert into utilisateur (pseudo, nom,prenom, email, telephone,rue, code_postal,ville, mot_de_passe, credit, administrateur, actif) values (:pseudo, :nom, :prenom, :email, :telephone, :rue, :codePostal, :ville, :motDePasse, :credit, :administrateur, :actif)";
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


        String sql = "select *  from utilisateur where pseudo =:pseudo and mot_de_passe=:motDePasse";
        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("pseudo",pseudo);
        map.addValue("motDePasse", mot_de_passe);
        Utilisateur user = namedParameterJdbcTemplate.queryForObject(sql, map, new BeanPropertyRowMapper<>(Utilisateur.class));

        return user;
    }

 @Override
 public Utilisateur findById(long id_utilisateur){
        String sql="select * from utilisateur where id_utilisateur=:id_utilisateur";
        MapSqlParameterSource map = new MapSqlParameterSource();
                map.addValue("id_utilisateur", id_utilisateur);
     Utilisateur user = namedParameterJdbcTemplate.queryForObject(sql, map, new BeanPropertyRowMapper<>(Utilisateur.class));
        return user;
 }

    @Override
    public Utilisateur findByPseudo(String pseudo){
        String sql="select * from utilisateur where pseudo=:pseudo";
        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("pseudo", pseudo);
        Utilisateur user = namedParameterJdbcTemplate.queryForObject(sql, map, new BeanPropertyRowMapper<>(Utilisateur.class));
        return user;
    }


    /*
    ce qu'on s'attend de moi c'est que je dois pouvoir modifier chaque attribut de la classe utilisateur
    (pseudo nom prenom email telephone rue code postal ville)
    et que l'utilisateur devrait pouvoir changer que ce qu'il veut et pas tout
    */

    @Override
    public void miseAJourDuCompte(Utilisateur profilUtilisateur) {
        String sql = "update utilisateur  set pseudo=:pseudo, nom=:nom,prenom=:prenom, email=:email, telephone=:telephone,rue=:rue, code_postal=:codePostal,ville=:ville where id_utilisateur = :id_utilisateur";
        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(profilUtilisateur);
        namedParameterJdbcTemplate.update(sql,map);
    }

    @Override
    public void changementMDP(Utilisateur profilUtilisateur) {
        String sql = "update utilisateur  set  mot_de_passe=:motDePasse where id_utilisateur = :id_utilisateur";
        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(profilUtilisateur);
        namedParameterJdbcTemplate.update(sql,map);

    }

    @Override
    public void deleteCompte(long id) {

    }
}
