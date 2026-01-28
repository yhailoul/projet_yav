package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.ArticleVenduManager;
import fr.eni.projetyav.bll.CategorieManager;
import fr.eni.projetyav.bll.EnchereManager;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.bo.Enchere;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class CategorieController {

    private final ArticleVenduManager articleVenduManager;
   CategorieManager categorieManager;

    public CategorieController(CategorieManager categorieManager, ArticleVenduManager articleVenduManager){
        this.categorieManager = categorieManager;
        this.articleVenduManager = articleVenduManager;
    }
    @GetMapping("/categorie")
    public String afficherCategorie(Model model) {
        List<Categorie> listeCategorie = categorieManager.voirLesCategories();
        model.addAttribute("listeCategorie", listeCategorie);
        return "index";
    }
}
