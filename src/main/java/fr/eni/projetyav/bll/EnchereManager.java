package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.bo.Utilisateur;

import java.util.List;

public interface EnchereManager {

//    //JE LAISSE TOUT EN COMMENTAIRE, JE COMMENCE FINALLY PAR LA DAL
////    //l'utilisateur connecté ou pas y a accès
//    List<Enchere>  voirToutesLesEncheres();

    void proposerEnchere(long id_enchere, Utilisateur utilisateur, long montantEnchere);

//    //je sais pas si ça se créer automatique à l'ajout d'un article
//    void creerEnchere(Enchere enchere);

    Enchere trouverEnchereParId(long id);

    //possibilité de modifier jusqu'au début des enchères me semble t il
    void modifEnchere(Enchere enchere);

    //ou annulerVente? le nom du diagramme etat vente
    void supprimerEnchere(long id);

//
//    List<Enchere> listeEncheresEnCours();
}
