package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.UtilisateurRepository;
import org.springframework.stereotype.Service;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    UtilisateurRepository utilisateurRepository;

    public UtilisateurServiceImpl(UtilisateurRepository utilisateurRepository) {
        super();
        this.utilisateurRepository = utilisateurRepository;
    }
    @Override
    public Utilisateur utilisateurExiste(String pseudo, String mot_de_passe) {
        Utilisateur user = this.utilisateurRepository.seConnecter(pseudo, mot_de_passe);
        if (user != null && user.getMotDePasse().equals(mot_de_passe)) {
            return user;
        }
        return null;
    }
}
