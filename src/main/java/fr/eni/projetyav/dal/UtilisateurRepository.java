package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dto.ModificationProfilDTO;


public interface UtilisateurRepository  {

     public void creerCompte(Utilisateur utilisateur);
     // je cherche si ce qu'il a été saisi est dans la base de données (association et mdp comme clé de recherche dans la base de données)

    //je vais chercher un utilisateur par le mail saisi

    public  Utilisateur seConnecter(String pseudo, String mot_de_passe);


    Utilisateur findById(long id_utilisateur);


    void miseAJourDuCompte(Utilisateur profilUtilisateur);// je modifie un aspect du compte


    public void changementMDP (); //je modifie le mdp.
    public void deleteCompte(long id); //je delete un compte avec l'id du compte donné.

}
