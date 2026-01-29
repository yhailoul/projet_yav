package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.CategorieManager;
import fr.eni.projetyav.bll.EnchereManager;
import fr.eni.projetyav.bo.Enchere;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class PageAccueilController {
//pour que toutes les pages aient une page d'accueil commune

    private final CategorieManager categorieManager;
    private final EnchereManager enchereManager;

    public PageAccueilController(CategorieManager categorieManager,
                                 EnchereManager enchereManager){
        this.categorieManager = categorieManager;
        this.enchereManager = enchereManager;
    }


    @GetMapping("/")
    public String homepage(Model model){
        model.addAttribute("listeCategorie",
                categorieManager.voirLesCategories());

        List<Enchere> toutesLesEncheres = enchereManager.voirToutesLesEncheres();
        System.out.println("=== TOUTES LES ENCHERES ===");
        toutesLesEncheres.forEach(System.out::println);

        model.addAttribute("listeEnchere", toutesLesEncheres);
        model.addAttribute("listeEnchere",
                enchereManager.voirToutesLesEncheres());
        System.out.println(enchereManager.voirToutesLesEncheres());
        return "index";
    }

}
