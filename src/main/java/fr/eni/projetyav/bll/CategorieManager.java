package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Categorie;

import java.util.List;


public interface CategorieManager {

//    //Yasmine l'administrateur seul peut créer une catégorie
//    void ajouterCategorie(Categorie categorie);

//    //essentiellement utilisé dans la page d'accueil
    List<Categorie> listeCategorie();
}
