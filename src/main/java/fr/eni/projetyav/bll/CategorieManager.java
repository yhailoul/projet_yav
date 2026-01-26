package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.bo.Categorie;

import java.util.List;


public interface CategorieManager {

    //JE LAISSE TOUT EN COMMENTAIRE, JE COMMENCE FINALLY PAR LA DAL
//    l'administrateur seul peut créer une catégorie, modif et supprimer

 //essentiellement utilisé dans la page d'accueil

    List<Categorie> voirLesCategories();

void ajouterCategorie(Categorie categorie);

Categorie trouverCategorieParId(long id);

void modifCategorie(Categorie categorie);

void supprimerCategorie(long id);


}