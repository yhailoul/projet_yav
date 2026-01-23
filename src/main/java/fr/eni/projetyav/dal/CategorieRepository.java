package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Categorie;

import java.util.List;

public interface CategorieRepository {


//    l'administrateur seul peut créer une catégorie, modif et supprimer
    void ajouterCategorie(Categorie categorie);

    void modifCategorie(Categorie categorie);

    void supprimer(long id);



    //essentiellement utilisé dans la page d'accueil
    List<Categorie> listeCategorie();
}
