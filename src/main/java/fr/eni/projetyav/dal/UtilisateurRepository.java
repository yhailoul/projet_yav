package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Utilisateur;
import jdk.jshell.execution.Util;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface UtilisateurRepository  {

     public void creerCompte(Utilisateur utilisateur);
     // je cherche si ce qu'il a été saisi est dans la base de données (association et mdp comme clé de recherche dans la base de données)

    //je vais chercher un utilisateur par le mail saisi

    public  Utilisateur seConnecter(String pseudo, String mot_de_passe);

    public void  miseAJourDuCompte(); // je modifie un aspect du compte
    public void changementMDP (); //je modifie le mdp.
    public void deleteCompte(long id); //je delete un compte avec l'id du compte donné.

}
