package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.dal.CategorieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieManagerImpl implements CategorieManager{
    CategorieRepository categorieRepository;

    public CategorieManagerImpl(CategorieRepository categorieRepository){
        this.categorieRepository= categorieRepository;}


    @Override
    public List<Categorie> voirLesCategories() {
        return this.categorieRepository.voirLesCategories();
    }

    @Override
    public void ajouterCategorie(Categorie categorie) {
    this.categorieRepository.ajouterCategorie(categorie);

    }

    @Override
    public Categorie trouverCategorieParId(long id) {
    return this.categorieRepository.trouverCategorieParId(id);
    }

    @Override
    public void modifCategorie(Categorie categorie) {
    this.categorieRepository.modifCategorie(categorie);

    }

    @Override
    public void supprimerCategorie(long id) {
    this.categorieRepository.supprimerCategorie(id);

    }
}
