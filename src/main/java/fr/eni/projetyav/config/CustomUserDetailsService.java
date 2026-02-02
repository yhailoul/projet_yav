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
    private final PasswordEncoder passwordEncoder;

    public CustomUserDetailsService(JdbcTemplate jdbcTemplate, PasswordEncoder passwordEncoder) {
        this.jdbcTemplate = jdbcTemplate;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Chercher l'utilisateur dans USERS (pseudo uniquement)
        String sqlUser = "SELECT pseudo, password, actif FROM USERS WHERE pseudo = ?";

        try {
            Map<String, Object> userMap = jdbcTemplate.queryForMap(sqlUser, username);

            String pseudo = (String) userMap.get("pseudo");
            String password = (String) userMap.get("password");
            boolean actif = Boolean.TRUE.equals(userMap.get("actif"));

            // 2. Chercher les rôles dans ROLES
            String sqlRoles = "SELECT administrateur FROM ROLES WHERE pseudo = ?";
            List<String> roles = jdbcTemplate.queryForList(sqlRoles, String.class, pseudo);

            // 3. Convertir en GrantedAuthority
            List<GrantedAuthority> authorities = new ArrayList<>();

            // Ajouter ROLE_USER par défaut
            authorities.add(new SimpleGrantedAuthority("ROLE_USER"));

            // Ajouter les rôles depuis la table ROLES
            for (String role : roles) {
                // Assurez-vous que le rôle a le préfixe ROLE_
                if (!role.startsWith("ROLE_")) {
                    role = "ROLE_" + role;
                }
                authorities.add(new SimpleGrantedAuthority(role));
            }

            // 4. Créer CustomUserDetails
            Utilisateur utilisateur = new Utilisateur();
            utilisateur.setPseudo(pseudo);
            utilisateur.setPassword(password);
            utilisateur.setActif(actif);
            utilisateur.setAdministrateur(roles.contains("ROLE_ADMIN") ? "true" : "false");

            return new CustomUserDetails(utilisateur, authorities);

        } catch (EmptyResultDataAccessException e) {
            throw new UsernameNotFoundException("Utilisateur non trouvé: " + username);
        }
    }
}