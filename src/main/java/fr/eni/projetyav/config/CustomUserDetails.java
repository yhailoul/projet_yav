package fr.eni.projetyav.config;

import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class CustomUserDetails implements UserDetails {

    private final Utilisateur utilisateur;

    public CustomUserDetails(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Si l'utilisateur est administrateur, on lui donne le rôle ADMIN
        if (utilisateur.isAdministrateur()) {
            return Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN"));
        }
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getPassword() {
        return utilisateur.getMotDePasse(); // Le mot de passe doit être déjà hashé
    }

    @Override
    public String getUsername() {
        return utilisateur.getPseudo();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return utilisateur.isActif(); // Utilise le champ actif de votre utilisateur
    }

    // Méthodes utiles pour accéder aux informations supplémentaires de l'utilisateur
    public Long getId() {
        return utilisateur.getId_utilisateur();
    }

    public String getEmail() {
        return utilisateur.getEmail();
    }

    public Long getTelephone(){return utilisateur.getTelephone();}

    public String getRue(){return utilisateur.getRue();}

    public Long getCodePostal(){return utilisateur.getCodePostal();}

    public String getVille(){return utilisateur.getUtilisateur();}

    public String getPrenom() {
        return utilisateur.getPrenom();
    }

    public String getNom() {
        return utilisateur.getNom();
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }
}