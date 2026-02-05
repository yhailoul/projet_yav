package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.ArticleVenduManager;
import fr.eni.projetyav.bll.CategorieManager;
import fr.eni.projetyav.bll.EnchereManager;
import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.bo.Enchere;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class PageAccueilController {
//pour que toutes les pages aient une page d'accueil commune

    private final CategorieManager categorieManager;
    private final EnchereManager enchereManager;

    //POUR TESTER PARCE QUE D'ICI J'AI ACCES A PRESQUE TOUT
    private final ArticleVenduManager articleVenduManager;

    public PageAccueilController(CategorieManager categorieManager,
                                 EnchereManager enchereManager, ArticleVenduManager articleVenduManager){
        this.categorieManager = categorieManager;
        this.enchereManager = enchereManager;
        this.articleVenduManager = articleVenduManager;
    }


    @GetMapping("/")
    public String homepage( @RequestParam(name="id_categorie", required=false) Integer id_categorie,
                            @RequestParam(name="nomArticle", required=false) String nomArticle,
                            Model model){
        model.addAttribute("listeCategorie",
                categorieManager.voirLesCategories());

//        List<Enchere> listeEncheresEnCours = enchereManager.listeEncheresEnCours();
//        System.out.println("=== TOUTES LES ENCHERES ===");
//        listeEncheresEnCours.forEach(System.out::println);
//        model.addAttribute("encheres", listeEncheresEnCours);
//        System.out.println(enchereManager.listeEncheresEnCours());
        List<ArticleVendu> venteEnCours = articleVenduManager.chercherVenteEnCours();
        System.out.println("=== TOUTES LES ENCHERES EN COURS ===");
        venteEnCours.forEach(System.out::println);
        model.addAttribute("venteEnCours", venteEnCours);
        System.out.println(articleVenduManager.chercherVenteEnCours());

        model.addAttribute("listeCategorie", categorieManager.voirLesCategories());
        // Liste complète
        List<ArticleVendu> listeArticle = articleVenduManager.voirArticleVendu();
        model.addAttribute("listeArticle", listeArticle);

        // Filtre par nom
        List<ArticleVendu> parNom = new ArrayList<>();
        if(nomArticle != null && !nomArticle.isEmpty()) {
            parNom = articleVenduManager.chercherArticleVenduNom(nomArticle);
        }
        model.addAttribute("parNom", parNom);

        // Filtre par catégorie
        List<ArticleVendu> parCategorie = new ArrayList<>();
        if(id_categorie != null) {
            parCategorie = articleVenduManager.chercherArticleVenduCategorie(id_categorie);
        }
        model.addAttribute("parCategorie", parCategorie);

        return "index";
    }

    //POUR TESTER PARCE QUE D'ICI J'AI ACCES A PRESQUE TOUT
    @GetMapping("/article")
    public String displayArticle(
            @RequestParam(name="id_categorie", required=false) Integer id_categorie,
            @RequestParam(name="nomArticle", required=false) String nomArticle,
            Model model) {

        model.addAttribute("listeCategorie", categorieManager.voirLesCategories());
        // Liste complète
        List<ArticleVendu> listeArticle = articleVenduManager.voirArticleVendu();
        model.addAttribute("listeArticle", listeArticle);

        // Filtre par nom
        List<ArticleVendu> parNom = new ArrayList<>();
        if(nomArticle != null && !nomArticle.isEmpty()) {
            parNom = articleVenduManager.chercherArticleVenduNom(nomArticle); // ✅ passer le param
        }
        model.addAttribute("parNom", parNom);

        // Filtre par catégorie
        List<ArticleVendu> parCategorie = new ArrayList<>();
        if(id_categorie != null) {
            parCategorie = articleVenduManager.chercherArticleVenduCategorie(id_categorie);
        }
        model.addAttribute("parCategorie", parCategorie);



        return "index";
    }

//    public String displayArticle(@RequestParam(name="id_categorie", required=false) Integer id_categorie, @RequestParam(name="nomArticle" , required=false) String nomArticle, Model model){
//        System.out.println("\nListe des Articles : ");
//        System.out.println(this.articleVenduManager.voirArticleVendu());
//        List<ArticleVendu> listeArticle= articleVenduManager.voirArticleVendu();
//        System.out.println(listeArticle);
//        model.addAttribute("listeArticle", listeArticle);
//
//        List<ArticleVendu> parNom= articleVenduManager.chercherArticleVenduNom();
//        model.addAttribute("parNom", parNom);
//        if(listeArticle.isEmpty()) {
//            System.out.println("La liste est vide !");
//        }
//
//        List<ArticleVendu> parCategorie= articleVenduManager.chercherArticleVenduCategorie(id_categorie);
//        model.addAttribute("parCategorie", parCategorie);
//        if(listeArticle.isEmpty()) {
//            System.out.println("La liste est vide !");
//        }
//
//        return "index";
//        //return "view_article";

//    }

//
//    @GetMapping("/article/details")
//    public String displayArticleDetails(@RequestParam(name="id") long id, Model model){
//        ArticleVendu articleVendu= articleVenduManager.chercherArticleVendu(id);
//        List<Categorie>listeCategorie = categorieManager.voirLesCategories();
//        System.out.println("article : "+ articleVendu);
//        model.addAttribute("getId_categorie", articleVendu.getCategorie().getId_categorie());
//        model.addAttribute("article", articleVendu);
//        model.addAttribute("listeCategorie",listeCategorie);
//        return "view_article_details";
//    }
    @GetMapping("/article/details")
    public String displayArticleDetails(@RequestParam(name="id") long id, Model model) {
        // On cherche l'article, sans filtrer par utilisateur
        ArticleVendu articleVendu = articleVenduManager.chercherArticleVendu(id);


        List<Categorie> listeCategorie = categorieManager.voirLesCategories();

        model.addAttribute("selectedTypeId",
                articleVendu.getCategorie() != null ? articleVendu.getCategorie().getId_categorie() : null);
        model.addAttribute("article", articleVendu);
        model.addAttribute("listeCategorie", listeCategorie);

        return "view_article_details";
    }
    // POUR TESTER JE METS çA LA ET APRES JE METTRAI çA DANS UTILISATEUR CONTROLLER
//    @PostMapping("/article/create")
//    public String createArticle(@ModelAttribute("article") ArticleVendu articleVendu){
//        this.articleVenduManager.ajouterArticleVendu(articleVendu);
//        return"redirect:/view_articles";
//    }

}
