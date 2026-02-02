package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Roles;
import fr.eni.projetyav.bo.Users;
import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.rowMapper.UtilisateurRowMapper;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class UtilisateurRepositorySql implements UtilisateurRepository {



    JdbcTemplate jdbcTemplate;
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    PasswordEncoder passwordEncoder;

    public UtilisateurRepositorySql(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate, PasswordEncoder passwordEncoder) {
        super();
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
        this.passwordEncoder = passwordEncoder;
    }
    @Override
    public String hashPassword(String rawPassword){
        return passwordEncoder.encode(rawPassword);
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
    public void creerCompte(Utilisateur utilisateur)  {
        //il y a une contrainte UNIQUE dans la BDD, du coup, si je l'ai bien respectée, je pourrais créer un compte.
        if (notUniquePseudoAndEmail(utilisateur.getPseudo(),utilisateur.getEmail())==1) {
            //creation d'un id
            GeneratedKeyHolder key = new GeneratedKeyHolder();
                /*mot_de_passe=:motDePasse (pour avoir le getter plus facilement
                  même chose pour code_postal=:codePostal*/
            String sqlUtilisateurs ="insert into utilisateur (pseudo, nom, prenom, email, telephone, rue, code_postal, ville, mot_de_passe, credit, administrateur, actif) VALUES (:pseudo, :nom, :prenom, :email, :telephone, :rue, :code_postal, :ville, :mot_de_passe, :credit, :administrateur, :actif);";

            SqlParameterSource mapUtilisateurs = new MapSqlParameterSource()
                    .addValue("pseudo", utilisateur.getPseudo())
                    .addValue("nom", utilisateur.getNom())
                    .addValue("prenom", utilisateur.getPrenom())
                    .addValue("email", utilisateur.getEmail())
                    .addValue("telephone", utilisateur.getTelephone())
                    .addValue("rue", utilisateur.getRue())
                    .addValue("codePostal", utilisateur.getCodePostal())
                    .addValue("ville", utilisateur.getVille())
                    .addValue("motDePasse", hashPassword(utilisateur.getPassword())) // Hash du mot de passe
                    .addValue("credit", utilisateur.getCredit())
                    .addValue("administrateur", utilisateur.getAdministrateur())
                    .addValue("actif", utilisateur.isActif());
            namedParameterJdbcTemplate.update(sqlUtilisateurs, mapUtilisateurs, key);

            //si la key a une valeur, cette valeur sera ajoutée à la creation de l'utilisateur.
            if (key.getKey() != null) {
                utilisateur.setId_utilisateur(key.getKey().longValue());
            }


            String sqlUsers = "insert into USERS (pseudo, password, actif) values (:pseudo, :password, :actif);";
            Users users = new Users();
            users.setPseudo(utilisateur.getPseudo());
            users.setMotDePasse(utilisateur.getPassword());
            users.setActif(utilisateur.isActif());
            BeanPropertySqlParameterSource mapUsers = new BeanPropertySqlParameterSource(users);
            namedParameterJdbcTemplate.update(sqlUsers,mapUsers);

            String sqlRoles = "insert into ROLES (pseudo, administrateur) values(:pseudo, 'ROLE_EMPLOYE');";
            Roles role = new Roles();
            role.setPseudo(utilisateur.getPseudo());
            BeanPropertySqlParameterSource mapRoles = new BeanPropertySqlParameterSource(role);
            namedParameterJdbcTemplate.update(sqlRoles, mapRoles);
                 }

    }


        @Override
        //fait la même chose que dans getbyId()
    public  Utilisateur seConnecter(String pseudo, String mot_de_passe) {
        //techniquement, elle est une méthode inutile puisque spring gère la vérif du mdp

        return findByPseudo(pseudo);
    }

    @Override
    public Utilisateur findByPseudo(String pseudo) {
        String sql = "select * from utilisateur where pseudo = :pseudo AND if actif= true";
        MapSqlParameterSource map = new MapSqlParameterSource("pseudo", pseudo);

        List<Utilisateur> users = namedParameterJdbcTemplate.query(
                sql, map, new BeanPropertyRowMapper<>(Utilisateur.class));
        if (users.isEmpty()){
            return null;
        }
        return users.get(0);
    }


@Override
public Utilisateur findById(long id_utilisateur) {
    String sql = "SELECT * FROM utilisateur WHERE id_utilisateur = :id_utilisateur AND if actif = true ";
    MapSqlParameterSource map = new MapSqlParameterSource("id_utilisateur", id_utilisateur);

    List<Utilisateur> users = namedParameterJdbcTemplate.query(
            sql, map, new BeanPropertyRowMapper<>(Utilisateur.class)
    );

    if (users.isEmpty()) {
        return null;
    }

    return users.get(0);
}

    @Override
    public Utilisateur miseAJourDuCompte(Utilisateur profilUtilisateur) {
        String sql = "update utilisateur  set pseudo=:pseudo, nom=:nom,prenom=:prenom, email=:email, telephone=:telephone,rue=:rue, code_postal=:codePostal,ville=:ville, mot_de_passe=:password where id_utilisateur = :id_utilisateur";
        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(profilUtilisateur);
        int result = namedParameterJdbcTemplate.update(sql, map);
        return findById(result);

    }
    @Override
    public void deleteCompte(long id_utilisateur) {
        String sql = "UPDATE utilisateur SET actif = :actif WHERE id_utilisateur = :id_utilisateur";
        //il faut prendre en considération que dans SQL actif est un bit et qu'en java, actif est un boolean
        // Création d'un objet pour contenir les paramètres.
        Map<String, Object> params = new HashMap<>();
        params.put("actif", false); // Désactiver l'utilisateur
        params.put("id_utilisateur", id_utilisateur);

        // Exécution de la requête avec les paramètres.
        namedParameterJdbcTemplate.update(sql, params);
    }
    //fonction pour l'administrateur
    @Override
    public List<Utilisateur> viewAllUsers(){
        String sql = "select * from utilisateur";
        List<Utilisateur> utilisateurList = jdbcTemplate.query(sql, new UtilisateurRowMapper());
                return utilisateurList;
    }
    //fonction pour l'administrateur
    @Override
    public void deleteUserAdminPERMANENT(long id_utilisateur){
        String sql ="delete from utilisateur where id_utilisateur=:id_utilisateur on delete cascade";
        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("id_utilisateur",id_utilisateur);
        this.namedParameterJdbcTemplate.update(sql,map);
    }
    @Override
    public void mdpOublie(Utilisateur user){
        //hashage du mot de passe
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        String sql = "update utilisateur set mot_de_passe=:motDePasse where id_utilisateur=:id_utilisateur";
        BeanPropertySqlParameterSource map =  new BeanPropertySqlParameterSource(user);
        namedParameterJdbcTemplate.update(sql, map );
    }
}
