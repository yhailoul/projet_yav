package fr.eni.projetyav.config;

import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
                // Vérifier et ajouter le préfixe ROLE_ si nécessaire
                String roleName = role.toUpperCase();
                if (!roleName.startsWith("ROLE_")) {
                    roleName = "ROLE_" + roleName;
                }
                authorities.add(new SimpleGrantedAuthority(roleName));
            }

            // Si aucun rôle n'est trouvé, ROLE_USER par défaut
            if (authorities.isEmpty()) {
                // Logique pour attribuer automatiquement le rôle ADMIN
                if (estUtilisateurAdmin(pseudo)) {
                    authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
                } else {
                    authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
                }
            }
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

    private boolean estUtilisateurAdmin(String pseudo) {
        // Liste des utilisateurs qui doivent avoir le rôle ADMIN par défaut
        List<String> adminUsers = List.of("vanina", "almo", "yamine");
        return adminUsers.contains(pseudo.toLowerCase());
    }
}