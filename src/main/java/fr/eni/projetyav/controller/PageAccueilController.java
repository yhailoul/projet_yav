package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.CategorieManager;
import fr.eni.projetyav.bll.EnchereManager;
import fr.eni.projetyav.bo.Enchere;
import org.jspecify.annotations.Nullable;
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

//        List<Enchere> listeEncheresEnCours = enchereManager.listeEncheresEnCours();
//        System.out.println("=== TOUTES LES ENCHERES ===");
//        listeEncheresEnCours.forEach(System.out::println);
//        model.addAttribute("encheres", listeEncheresEnCours);
//        System.out.println(enchereManager.listeEncheresEnCours());
        List<Enchere> listeToutesLesEncheres = enchereManager.voirToutesLesEncheres();
        System.out.println("=== TOUTES LES ENCHERES ===");
        listeToutesLesEncheres.forEach(System.out::println);
        model.addAttribute("encheres", listeToutesLesEncheres);
        System.out.println(enchereManager.voirToutesLesEncheres());
        return "index";
    }

}
