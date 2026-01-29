package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.ArticleVenduManager;
import fr.eni.projetyav.bll.CategorieManager;
import fr.eni.projetyav.bll.EnchereManager;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.bo.Enchere;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class CategorieController {

    private final CategorieManager categorieManager;

    public CategorieController(CategorieManager categorieManager){
        this.categorieManager = categorieManager;
    }

    @GetMapping("/categorie")
    public String afficherCategorie(Model model) {
        List<Categorie> listeCategorie = categorieManager.voirLesCategories();
        model.addAttribute("listeCategorie", listeCategorie);
        return "view_categorie";
    }
}
