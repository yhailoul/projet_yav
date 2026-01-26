package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Categorie;
import org.springframework.stereotype.Repository;

import java.util.List;


public interface CategorieRepository {


//    l'administrateur seul peut créer une catégorie, modif et supprimer
    void ajouterCategorie(Categorie categorie);

    void modifCategorie(Categorie categorie);

    void supprimerCategorie(long id);

    Categorie trouverCategorieParId(long id);

    //essentiellement utilisé dans la page d'accueil
    List<Categorie> voirLesCategories();
}
