package fr.eni.projetyav.config;

import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.UtilisateurRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final JdbcTemplate jdbcTemplate;

    public CustomUserDetailsService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        try {
            // 1. Récupérer l'utilisateur depuis la table USERS
            String sqlUser = "SELECT pseudo, password, actif FROM USERS WHERE pseudo = ?";
            var userMap = jdbcTemplate.queryForMap(sqlUser, username);

            String pseudo = (String) userMap.get("pseudo");
            String password = (String) userMap.get("password");
            boolean actif = Boolean.parseBoolean(userMap.get("actif").toString());

            // 2. Récupérer les rôles depuis la table ROLES
            String sqlRoles = "SELECT administrateur FROM ROLES WHERE pseudo = ?";
            List<Map<String, Object>> rolesResult = jdbcTemplate.queryForList(sqlRoles, username);

            // 3. Créer les autorisations avec le préfixe "ROLE_"
            List<GrantedAuthority> authorities = new ArrayList<>();

            for (Map<String, Object> roleMap : rolesResult) {
                String role = (String) roleMap.get("administrateur");
                // Assurez-vous que le rôle a le préfixe "ROLE_"
                if (!role.startsWith("ROLE_")) {
                    role = "ROLE_" + role;
                }
                authorities.add(new SimpleGrantedAuthority(role));
            }

            // Si aucun rôle n'est trouvé, ajoutez ROLE_USER par défaut
            if (authorities.isEmpty()) {
                authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
            }
            //Si aucun rôle n'est trouvé, on donne automatiquement à vanina, almo et yamine le rôle d'admin

            // 4. Créer l'objet Utilisateur pour CustomUserDetails
            Utilisateur utilisateur = new Utilisateur();
            utilisateur.setPseudo(pseudo);
            utilisateur.setPassword(password);
            utilisateur.setActif(actif);

            return new CustomUserDetails(utilisateur, authorities);

        } catch (EmptyResultDataAccessException e) {
            throw new UsernameNotFoundException("Utilisateur '" + username + "' non trouvé");
        } catch (Exception e) {
            throw new UsernameNotFoundException("Erreur lors de la recherche de l'utilisateur: " + e.getMessage());
        }
    }
}