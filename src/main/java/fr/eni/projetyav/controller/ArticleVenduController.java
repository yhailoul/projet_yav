package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.ArticleVenduManager;
import fr.eni.projetyav.bll.CategorieManager;
import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.bo.Categorie;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ArticleVenduController {

    private final ArticleVenduManager articleVenduManager;
    CategorieManager categorieManager;

    public ArticleVenduController(ArticleVenduManager articleVenduManager, CategorieManager categorieManager) {
        this.articleVenduManager = articleVenduManager;
        this.categorieManager = categorieManager;
    }


    @GetMapping("/article")
    public String displayArticle(Model model){
        System.out.println("\nListe des Articles : ");
        System.out.println(this.articleVenduManager.voirArticleVendu());
        List<ArticleVendu> listeArticle= articleVenduManager.voirArticleVendu();
        System.out.println(listeArticle);

        model.addAttribute("listeArticle", listeArticle);
        return "view_article";

    }


    @GetMapping("/article/details")
    public String displayBarbieDetails(@RequestParam(name="id") long id, Model model){
        ArticleVendu articleVendu= articleVenduManager.chercherArticleVendu(id);
        List<Categorie>listeCategorie = categorieManager.voirLesCategories();
        System.out.println("articles : "+ articleVendu);
        model.addAttribute("selectedTypeId", articleVendu.getCategorie().getId_categorie());
        model.addAttribute("article:" + articleVendu);
        model.addAttribute("listeCategorie",listeCategorie);
        return "view_article_details";
    }



    @GetMapping("/article/add")
    public String addArticle(Model model, ArticleVendu articleVendu){
        model.addAttribute("article", new ArticleVendu());
        model.addAttribute("listeCategorie", categorieManager.voirLesCategories());
        return"add_article";
    }

    @PostMapping("/article/create")
    public String createArticle(@ModelAttribute("article") ArticleVendu articleVendu){
        this.articleVenduManager.ajouterArticleVendu(articleVendu);
        return"redirect:/view_articles";
    }




    @GetMapping("/article/delete")
    public String deleteArticle(@RequestParam(name="id") long id){
        articleVenduManager.supprimerArticleVendu(id);
        return"redirect:/view_articles";
    }



    @GetMapping("/article/update")
    public String updateArticle(Model model, ArticleVendu articleVendu){
        model.addAttribute("article", articleVendu);
        return"article_update";
    }

    @PostMapping("/article/update")
    public String updateArticle(@ModelAttribute("article") ArticleVendu articleVendu){
        this.articleVenduManager.modifArticleVendu(articleVendu);
        return"redirect:/article";
    }

}
