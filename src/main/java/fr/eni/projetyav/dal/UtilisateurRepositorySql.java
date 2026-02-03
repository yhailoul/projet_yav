package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.rowMapper.UtilisateurRowMapper;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class UtilisateurRepositorySql implements UtilisateurRepository {



    JdbcTemplate jdbcTemplate;
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;


    public UtilisateurRepositorySql(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate){
        super();
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;

    }


//                                 ----- CREATION D'UN COMPTE -----
    @Override
    public void creerCompte(Utilisateur utilisateur) {
        //verification manuelle des contraintes d'unicité

//        // Vérifier si le pseudo ou l'email existe déjà
//        if (pseudoExists(utilisateur.getPseudo())) {
//            throw new IllegalArgumentException("Ce pseudo est déjà utilisé");
//        }
//
//        if (emailExists(utilisateur.getEmail())) {
//            throw new IllegalArgumentException("Cet email est déjà utilisé");
//        }

        // Insertion dans la table utilisateur
        String sqlUtilisateur = "INSERT INTO utilisateur (pseudo, nom, prenom, email, telephone, rue, code_postal, ville, mot_de_passe, credit, administrateur, actif) VALUES (:pseudo, :nom, :prenom, :email, :telephone, :rue, :codePostal, :ville, :password, :credit, :administrateur, :actif)";

        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();

        MapSqlParameterSource paramsUtilisateur = new MapSqlParameterSource()
                .addValue("pseudo", utilisateur.getPseudo())
                .addValue("nom", utilisateur.getNom())
                .addValue("prenom", utilisateur.getPrenom())
                .addValue("email", utilisateur.getEmail())
                .addValue("telephone", utilisateur.getTelephone())
                .addValue("rue", utilisateur.getRue())
                .addValue("codePostal", utilisateur.getCodePostal())
                .addValue("ville", utilisateur.getVille())
                .addValue("mot_de_passe", utilisateur.getPassword())
                .addValue("credit", utilisateur.getCredit())
                .addValue("administrateur", utilisateur.getAdministrateur() != null ? utilisateur.getAdministrateur() : "ROLE_USER")
                .addValue("actif", utilisateur.isActif());

        namedParameterJdbcTemplate.update(sqlUtilisateur, paramsUtilisateur, keyHolder, new String[]{"id_utilisateur"});

        // Récupérer l'ID généré
        if (keyHolder.getKey() != null) {
            utilisateur.setId_utilisateur(keyHolder.getKey().longValue());
        }

        // 2. Insertion dans la table USERS (pour Spring Security)
        String sqlUsers = "INSERT INTO USERS (pseudo, password, actif) VALUES (:pseudo, :password, :actif)";

        MapSqlParameterSource paramsUsers = new MapSqlParameterSource()
                .addValue("pseudo", utilisateur.getPseudo())
                .addValue("password", utilisateur.getPassword()) // Utiliser le même hash
                .addValue("actif", utilisateur.isActif());

        namedParameterJdbcTemplate.update(sqlUsers, paramsUsers);

        // 3. Insertion dans la table ROLES
        String sqlRoles = "INSERT INTO ROLES (pseudo, administrateur) VALUES (:pseudo, :role)";

        MapSqlParameterSource paramsRoles = new MapSqlParameterSource()
                .addValue("pseudo", utilisateur.getPseudo())
                .addValue("role", "ROLE_EMPLOYE");

        namedParameterJdbcTemplate.update(sqlRoles, paramsRoles);
    }




//methode un peu inutile, spring security s'occupe de ça tout seul
        @Override
        //fait la même chose que dans getbyId()
    public  Utilisateur seConnecter(String pseudo, String mot_de_passe) {
        //techniquement, elle est une méthode inutile puisque spring gère la vérif du mdp

        return findByPseudo(pseudo);
    }

    @Override
    public Utilisateur findByPseudo(String pseudo) {
        String sql = "select * from utilisateur where pseudo = :pseudo ";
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

    @Override
    public Utilisateur miseAJourDuCompte(Utilisateur profilUtilisateur) {
        String sql = "update utilisateur  set pseudo=:pseudo, nom=:nom,prenom=:prenom, email=:email, telephone=:telephone,rue=:rue, code_postal=:codePostal,ville=:ville, mot_de_passe=:password where id_utilisateur = :id_utilisateur";
        BeanPropertySqlParameterSource map = new BeanPropertySqlParameterSource(profilUtilisateur);
        int result = namedParameterJdbcTemplate.update(sql, map);
        return findById(result);

    }

//    @Override
//    public int notUniquePseudoAndEmail(String pseudo, String email) {
//        if(notUniqueEmail(email)==1 && notUniquePseudo(pseudo)==1)
//        {return 1;}
//        else{return 0;}
//    }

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



//                 ------------             SECTION ADMIN               ------------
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
        String sql ="delete from utilisateur where id_utilisateur=:id_utilisateur --on delete cascade";
        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("id_utilisateur",id_utilisateur);
        this.namedParameterJdbcTemplate.update(sql,map);
    }
    @Override
    public void mdpOublie(Utilisateur user){

        String sql = "update utilisateur set mot_de_passe=:password where id_utilisateur=:id_utilisateur";
        BeanPropertySqlParameterSource map =  new BeanPropertySqlParameterSource(user);
        namedParameterJdbcTemplate.update(sql, map );
    }

//              ----  CONTROLES MANUELS POUR VERIFICATION DE LA CONTRAINTE D'UNICITE  ----
//                                            (INUTILE)
//    @Override
//    public int notUniquePseudo(String pseudo) {
//        String sql = "SELECT COUNT(*) FROM utilisateur WHERE pseudo = :pseudo";
//        MapSqlParameterSource map = new MapSqlParameterSource("pseudo", pseudo);
//        Integer count = namedParameterJdbcTemplate.queryForObject(sql, map, Integer.class);
//        if( count>0){return 1;}
//        else{return 0;}
//    }
//
//    @Override
//    public boolean pseudoExists(String pseudo) {
//        String sql = "SELECT COUNT(*) FROM utilisateur WHERE pseudo = :pseudo";
//        MapSqlParameterSource map = new MapSqlParameterSource("pseudo", pseudo);
//        Integer count = namedParameterJdbcTemplate.queryForObject(sql, map, Integer.class);
//        return count != null && count > 0;
//    }
//
//    @Override
//    public boolean emailExists(String email) {
//        String sql = "SELECT COUNT(*) FROM utilisateur WHERE email = :email";
//        MapSqlParameterSource map = new MapSqlParameterSource("email", email);
//        Integer count = namedParameterJdbcTemplate.queryForObject(sql, map, Integer.class);
//        return count != null && count > 0;
//    }
//
//    @Override
//    public int notUniqueEmail(String email) {
//            String sql = "SELECT COUNT(*) FROM utilisateur WHERE email = :email";
//            MapSqlParameterSource map = new MapSqlParameterSource("email", email);
//            Integer count = namedParameterJdbcTemplate.queryForObject(sql, map, Integer.class);
//            if( count >0){return 1;}
//            else{return 0;}
//
//    }
//    @Override
//    public boolean isPseudoUnique(String pseudo) {
//        return !pseudoExists(pseudo);
//    }
//
//    @Override
//    public boolean isEmailUnique(String email) {
//        return !emailExists(email);
//    }
}
