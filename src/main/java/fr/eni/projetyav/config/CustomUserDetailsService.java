package fr.eni.projetyav.config;

import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.UtilisateurRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final JdbcTemplate jdbcTemplate;

    public CustomUserDetailsService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public UserDetails loadUserByUsername(String pseudo) throws UsernameNotFoundException {
        // 1. Récupérer l'utilisateur depuis USERS
        String sqlUser = "SELECT pseudo, password, actif FROM USERS WHERE pseudo = ?";

        try {
            UserDetails user = jdbcTemplate.queryForObject(sqlUser, (rs, rowNum) -> {
                String username = rs.getString("pseudo");
                String password = rs.getString("password"); // ← TON HASH BCrypt
                boolean enabled = rs.getBoolean("actif");

                // 2. Charger les rôles depuis ROLES
                String sqlRoles = "SELECT administrateur FROM ROLES WHERE pseudo = ?";
                List<String> roles = jdbcTemplate.queryForList(sqlRoles, String.class, pseudo);

                List<GrantedAuthority> authorities = roles.stream()
                        .map(role -> new SimpleGrantedAuthority(role)) // ROLE_USER, ROLE_ADMIN
                        .collect(Collectors.toList());

                return User.builder()
                        .username(username)
                        .password(password) // ← IMPORTANT : le hash tel quel
                        .authorities(authorities)
                        .accountExpired(false)
                        .accountLocked(false)
                        .credentialsExpired(false)
                        .disabled(!enabled)
                        .build();
            }, pseudo);

            return user;

        } catch (EmptyResultDataAccessException e) {
            throw new UsernameNotFoundException("Utilisateur introuvable: " + pseudo);
        }
    }
}