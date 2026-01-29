package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.ArticleVenduManager;
import fr.eni.projetyav.bll.EnchereManager;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.bo.Enchere;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class EnchereController {

    private final ArticleVenduManager articleVenduManager;
    EnchereManager enchereManager;

    public EnchereController(EnchereManager enchereManager, ArticleVenduManager articleVenduManager){
        this.enchereManager = enchereManager;
        this.articleVenduManager = articleVenduManager;
    }

//    @GetMapping("/")
//    public String afficherIndex(Model model) {
//        List<Enchere> listeEncheres = enchereManager.voirToutesLesEncheres();
//        model.addAttribute("listeEncheres", listeEncheres);
//        return "index";
//    }

//
//    @GetMapping("/")
//    public String index(){return "index";}

//    @GetMapping("/enchere")
//    public String displayEncheres(Model model){
//        List<Enchere> enchereList = enchereManager.voirToutesLesEncheres();
//
//        model.addAttribute("enchereList", enchereList);
//        return "view_enchere";
//    }

}
