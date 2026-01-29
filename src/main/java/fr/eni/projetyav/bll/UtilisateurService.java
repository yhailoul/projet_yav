package fr.eni.projetyav.bll;


import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dto.ModificationProfilDTO;

import java.util.List;

public interface UtilisateurService {

    String hashPassword(String rawPassword);

    boolean verifyHashedPassword(String rawPassword, String hashedPassword);

    public Utilisateur utilisateurExiste(String pseudo, String mot_de_passe);


    public void insertionProfilDansBDD(Utilisateur utilisateur);

    // champs qu'on peut modifier: pseudo nom prenom email telephone rue code postal ville
    public void modificationProfil(Utilisateur utilisateur);

    public Utilisateur getUserById(long id);
    boolean verifierMotDePasse(String pseudo, String mdp);


    void eliminationProfil(long id_utilisateur);

    void modificationMdpOublie(Utilisateur user);

    List<Utilisateur> readAll();

    void permanentDeleteUser(long id);

    List<Utilisateur> voirTousUtilisateurs();
}
