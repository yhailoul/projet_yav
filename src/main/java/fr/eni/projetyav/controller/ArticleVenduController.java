package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.ArticleVenduManager;
import fr.eni.projetyav.bll.CategorieManager;
import fr.eni.projetyav.bll.StorageManager;
import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.uploadingfiles.storage.StorageFileNotFoundException;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class ArticleVenduController {

    private final ArticleVenduManager articleVenduManager;
    CategorieManager categorieManager;
    StorageManager storageManager;


    public ArticleVenduController(ArticleVenduManager articleVenduManager, CategorieManager categorieManager,
                                  StorageManager storageManager) {
        this.articleVenduManager = articleVenduManager;
        this.categorieManager = categorieManager;
        this.storageManager = storageManager;
    }

//
//    @GetMapping("/article")
//    public String displayArticle(Model model){
//        System.out.println("\nListe des Articles : ");
//        System.out.println(this.articleVenduManager.voirArticleVendu());
//        List<ArticleVendu> listeArticle= articleVenduManager.voirArticleVendu();
//        System.out.println(listeArticle);
//
//        model.addAttribute("listeArticle", listeArticle);
//        return "view_article";
//
//    }
//
//
//    @GetMapping("/article/details")
//    public String displayBarbieDetails(@RequestParam(name="id") long id, Model model){
//        ArticleVendu articleVendu= articleVenduManager.chercherArticleVendu(id);
//        List<Categorie>listeCategorie = categorieManager.voirLesCategories();
//        System.out.println("articles : "+ articleVendu);
//        model.addAttribute("selectedTypeId", articleVendu.getCategorie().getId_categorie());
//        model.addAttribute("article:" + articleVendu);
//        model.addAttribute("listeCategorie",listeCategorie);
//        return "view_article_details";
//    }



    @GetMapping("/article/add")
    public String addArticle(Model model, ArticleVendu articleVendu, Categorie categorie){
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
        return"update_article";
    }

    @PostMapping("/article/update")
    public String updateArticle(@ModelAttribute("article") ArticleVendu articleVendu){
        this.articleVenduManager.modifArticleVendu(articleVendu);
        return"redirect:/article";
    }

    @GetMapping("/article/view")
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



        return "view_article";
    }

//
//    @GetMapping("/upload")
//    public String listUploadedFiles(Model model) {
//        model.addAttribute("files", storageManager.loadAll().map(
//                        path -> MvcUriComponentsBuilder.fromMethodName(ArticleVenduController.class,
//                                "serveFile", path.getFileName().toString()).build().toUri().toString())
//                .collect(Collectors.toList()));
//
//        return "uploadForm";
//    }
//
//    @GetMapping("/file/jesaispas")
//    @ResponseBody
//    public ResponseEntity<Resource> serveFile(@PathVariable String filename){
//
//        Resource file = (Resource) storageManager.loadAsResource(filename);
//
//        if(file == null)
//            return  ResponseEntity.notFound().build();
//
//        return  ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,
//                "attachment; filename=\""+ file.getFilename() + "\"").body(file);
//    }
//
//    @PostMapping("/upload")
//    public String handleFileUpload (@RequestParam("file") MultipartFile file,
//                                    RedirectAttributes redirectAttributes){
//        storageManager.store(file);
//        redirectAttributes.addFlashAttribute("message",
//                "Votre fichier a été téléchargé avec succès" + file.getOriginalFilename() + "!");
//
//        return "redirect:/vendre";
//    }
//
//    @ExceptionHandler(StorageFileNotFoundException.class)
//    public ResponseEntity<?>
//    handleStorageFileNotFound(StorageFileNotFoundException exc) {
//        return ResponseEntity.notFound().build();
//    }
//
//

}
