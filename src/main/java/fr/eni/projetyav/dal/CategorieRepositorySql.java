package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Categorie;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

import org.springframework.stereotype.Repository;

import java.util.List;

@Profile("dev")
@Primary
@Repository
public class CategorieRepositorySql implements CategorieRepository {
    @Override
    public void ajouterCategorie(Categorie categorie) {

    }

    @Override
    public void modifCategorie(Categorie categorie) {

    }

    @Override
    public void supprimerCategorie(long id) {

    }

    @Override
    public Categorie trouverCategorieParId(long id) {
        return null;
    }

    @Override
    public List<Categorie> voirLesCategories() {
        return List.of();
    }
}
