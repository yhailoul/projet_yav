package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Utilisateur;

import java.util.List;


public interface UtilisateurRepository  {

    String hashPassword(String rawPassword);

    //sert à calculer combien de fois des pseudo ou des adresses mail sont apparues dans la table utilisateur
    int notUniquePseudo(String pseudo);
    public boolean pseudoExists(String pseudo);
    public boolean emailExists(String email);
    int notUniqueEmail(String email);

    public void creerCompte(Utilisateur utilisateur);
     // je cherche si ce qu'il a été saisi est dans la base de données (association et mdp comme clé de recherche dans la base de données)

    //je vais chercher un utilisateur par le mail saisi

    public  Utilisateur seConnecter(String pseudo, String mot_de_passe);


    Utilisateur findById(long id_utilisateur);


    Utilisateur findByPseudo(String pseudo);

    Utilisateur miseAJourDuCompte(Utilisateur profilUtilisateur);// je modifie un aspect du compte
    int notUniquePseudoAndEmail (String pseudo, String email);


    public void deleteCompte(long id_utilisateur); //je désactive uniquement un compte avec l'id du compte donné, parce que je ne veux pas perdre des informations importantes

    List<Utilisateur> viewAllUsers();

    public void deleteUserAdminPERMANENT(long id_utilisateur);

    void mdpOublie(Utilisateur user);

    // Version simplifiée si vous avez besoin de garder les anciennes méthodes
    boolean isPseudoUnique(String pseudo);

    boolean isEmailUnique(String email);
}
