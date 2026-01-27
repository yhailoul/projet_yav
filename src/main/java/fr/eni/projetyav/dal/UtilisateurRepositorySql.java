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
    // je compte le nombre de fois un pseudo apparait
    public int notUniquePseudo(String pseudo){
        String sql = "SELECT COUNT(*) AS nombre_pseudo FROM utilisateur WHERE pseudo = :pseudo";
        MapSqlParameterSource map = new MapSqlParameterSource("pseudo", pseudo);
        return namedParameterJdbcTemplate.queryForObject(sql, map, Integer.class);

    }
    @Override
    // je compte le nombre de fois un mail apparait
    public int notUniqueEmail(String email){
        String sql = "SELECT COUNT(*) AS nombre_emails FROM utilisateur where email=:email";
        MapSqlParameterSource map = new MapSqlParameterSource("email", email);
        return namedParameterJdbcTemplate.queryForObject(sql, map, Integer.class);
    }

    @Override
    public int notUniquePseudoAndEmail (String pseudo, String email){
        // la je vérifie combien de fois le pseudo et l'email sont apparus,
        int countPseudo = notUniquePseudo(pseudo);
        int countEmail = notUniqueEmail(email);
        //si j'ai plus d'une fois alors ça veut dire que je n'ai pas respecté la contrainte d'unicité dans ma BDD
        if( countPseudo == 1 && countEmail ==1){
            return 1; //true ==> contrainte unique respectée
        }else{
            return 0; //false ==> contrainte unique non respectée
        }
            }

    @Override
    public void creerCompte(Utilisateur utilisateur) {
        //il y a une contrainte UNIQUE dans la BDD, du coup, si je l'ai bien respectée, je pourrais créer un compte.
        if (notUniquePseudoAndEmail(utilisateur.getPseudo(),utilisateur.getEmail())==1) {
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
    public Utilisateur findByPseudo(String pseudo) {
        String sql = "select * from utilisateur where pseudo = :pseudo";
        MapSqlParameterSource map = new MapSqlParameterSource("pseudo", pseudo);

        List<Utilisateur> users = namedParameterJdbcTemplate.query(
                sql, map, new BeanPropertyRowMapper<>(Utilisateur.class));
        if (users.isEmpty()){
            return null;
        }
        return users.get(0);
    }

// @Override
// public Utilisateur findById(long id_utilisateur){
//        String sql="select * from utilisateur where id_utilisateur=:id_utilisateur";
//        MapSqlParameterSource map = new MapSqlParameterSource();
//                map.addValue("id_utilisateur", id_utilisateur);
//     Utilisateur user = namedParameterJdbcTemplate.queryForObject(sql, map, new BeanPropertyRowMapper<>(Utilisateur.class));
//        return user;
// }

//    @Override
//    public Utilisateur findByPseudo(String pseudo){
//        String sql="select * from utilisateur where pseudo=:pseudo";
//        MapSqlParameterSource map = new MapSqlParameterSource();
//        map.addValue("pseudo", pseudo);
//        Utilisateur user = namedParameterJdbcTemplate.queryForObject(sql, map, new BeanPropertyRowMapper<>(Utilisateur.class));
//
//        return user;
//    }
@Override
public Utilisateur findById(long id_utilisateur) {
    String sql = "SELECT * FROM utilisateur WHERE id_utilisateur = :id_utilisateur";
    MapSqlParameterSource map = new MapSqlParameterSource("id_utilisateur", id_utilisateur);

    List<Utilisateur> users = namedParameterJdbcTemplate.query(
            sql, map, new BeanPropertyRowMapper<>(Utilisateur.class)
    );

    if (users.isEmpty()) {
        return null;
    }

    return users.get(0);
}


    /*
    ce qu'on s'attend de moi c'est que je dois pouvoir modifier chaque attribut de la classe utilisateur
    (pseudo nom prenom email telephone rue code postal ville)
    et que l'utilisateur devrait pouvoir changer que ce qu'il veut et pas tout
    */

    @Override
    public void miseAJourDuCompte(Utilisateur profilUtilisateur) {
        String sql = "update utilisateur  set pseudo=:pseudo, nom=:nom,prenom=:prenom, email=:email, telephone=:telephone,rue=:rue, code_postal=:codePostal,ville=:ville, mot_de_passe=:motDePasse where id_utilisateur = :id_utilisateur";
        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(profilUtilisateur);
        namedParameterJdbcTemplate.update(sql,map);
    }


    @Override
    public void deleteCompte(Utilisateur user) {
        String sql =" update utilisateur set actif=:actif where id_utilisateur=:id_utilisateur";
        BeanPropertySqlParameterSource map =  new BeanPropertySqlParameterSource(user);
        namedParameterJdbcTemplate.update(sql, map );
    }

    @Override
    public void mdpOublie(Utilisateur user){
        String sql = "update utilisateur set mot_de_passe=:motDePasse where id_utilisateur=:id_utilisateur";
        BeanPropertySqlParameterSource map =  new BeanPropertySqlParameterSource(user);
        namedParameterJdbcTemplate.update(sql, map );
    }
}
