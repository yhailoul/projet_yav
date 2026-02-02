package fr.eni.projetyav.config;

import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.UtilisateurRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;

    public CustomUserDetailsService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Utilisateur utilisateur = utilisateurRepository.findByPseudo(username);

        if (utilisateur == null) {
            throw new UsernameNotFoundException("Utilisateur non trouvé avec le pseudo: " + username);
        }

        // Vérifiez si le compte est actif
        if (!utilisateur.isActif()) {
            throw new UsernameNotFoundException("Ce compte est désactivé");
        }

        return new CustomUserDetails(utilisateur);
    }
}