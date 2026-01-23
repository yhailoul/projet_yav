package fr.eni.projetyav.bll;


import fr.eni.projetyav.bo.Utilisateur;

public interface UtilisateurService {

    public Boolean utilisateurExiste(String pseudo, String mot_de_passe);


    void CanInsertUserIntoDb(Utilisateur utilisateur);
}
