package fr.eni.projetyav.bll;


import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dto.ModificationProfilDTO;

public interface UtilisateurService {

    public Utilisateur utilisateurExiste(String pseudo, String mot_de_passe);


    void CanInsertUserIntoDb(Utilisateur utilisateur);

    // champs qu'on peut modifier: pseudo nom prenom email telephone rue code postal ville
    Utilisateur modificationProfil (long id_utilisateur, ModificationProfilDTO profilDTO);

    boolean verifierMotDePasse(String pseudo, String mdp);
}
