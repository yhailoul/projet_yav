package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.ArticleVenduManager;
import fr.eni.projetyav.bll.CategorieManager;
import fr.eni.projetyav.bll.StorageManager;
import fr.eni.projetyav.bll.UtilisateurService;
import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.bo.Users;
import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.uploadingfiles.storage.StorageFileNotFoundException;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/utilisateur")
public class UtilisateurController {

    private final UtilisateurService userService;
    private final ArticleVenduManager articleVenduManager;
    private final StorageManager storageManager;
    private final CategorieManager categorieManager;
    private final UtilisateurService utilisateurService;

    public UtilisateurController(UtilisateurService userService, ArticleVenduManager articleVenduManager, StorageManager storageManager, CategorieManager categorieManager, UtilisateurService utilisateurService) {
        this.userService = userService;
        this.articleVenduManager = articleVenduManager;
        this.storageManager = storageManager;
        this.categorieManager = categorieManager;
        this.utilisateurService = utilisateurService;
    }

    // Méthode utilitaire pour récupérer l'utilisateur connecté
    private Utilisateur getCurrentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }

        // Récupère le CustomUserDetails de Spring Security
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        // Retourne l'objet Utilisateur
        assert userDetails != null;

        return null;
                //TODO
     //   return getUserByUserName userDetails.getUsername();
    }

    // Inscription de l'utilisateur
    @GetMapping("/inscription")
    public String newUser(Model model) {

        Utilisateur user = new Utilisateur();
        user.setPseudo("pseu");
        user.setEmail("test@test.com");
        user.setTelephone(606060606);
        user.setVille("rennes");
        user.setRue("paris");
        user.setCodePostal(56000);
        user.setNom("nom");
        user.setPrenom("prenom");


        model.addAttribute("user", user);
        return "signup_page";
    }

    @PostMapping("/register")
    public String signUpUser(/*@Valid*/ @ModelAttribute("user") Utilisateur user,
                             /*BindingResult bindingResult,*/
                             Model model) {
        /*if (bindingResult.hasErrors()) {
            return "signup_page";
        }*/

        this.userService.insertionProfilDansBDD(user);


        return "redirect:/";
    }


    @GetMapping("/profil")
    public String profile(Utilisateur utilisateur, Model model) {
        Utilisateur userFromDb = userService.getUserById(utilisateur.getId_utilisateur());
        model.addAttribute("utilisateur", utilisateur);

        return "view_user_profile";
    }

    // Modification du profil
    @GetMapping("/modificationProfil")
    public String modificationProfil(Authentication authentication, Model model) {
        Utilisateur currentUser = getCurrentUser(authentication);

        if (currentUser == null) {
            return "redirect:/login";
        }

        Utilisateur userFromDb = userService.getUserById(currentUser.getId_utilisateur());
        model.addAttribute("utilisateur", userFromDb);

        return "modification_profil";
    }

    @PostMapping("/update")
    public String updateUserProfile(@Valid @ModelAttribute("utilisateur") Utilisateur user,
                                    BindingResult bindingResult,
                                    Authentication authentication,
                                    Model model) {

        if (bindingResult.hasErrors()) {
            return "modification_profil";
        }

        Utilisateur currentUser = getCurrentUser(authentication);

        // Vérifier que l'utilisateur modifie bien SON profil
        if (currentUser == null || user.getId_utilisateur() != currentUser.getId_utilisateur()) {
            return "redirect:/login";
        }
            this.userService.modificationProfil(user);
        return "redirect:/utilisateur/profil";
    }

    // Suppression de son propre compte
    @GetMapping("/delete")
    public String deleteUser(Authentication authentication,
                             RedirectAttributes redirectAttributes) {

        Utilisateur currentUser = getCurrentUser(authentication);

        if (currentUser == null) {
            return "redirect:/login";
        }

        this.userService.eliminationProfil(currentUser.getId_utilisateur());

        // Invalider la session après suppression
        redirectAttributes.addFlashAttribute("success", "Compte supprimé avec succès !");
        return "redirect:/logout";
    }

    // --- ADMIN SECTION ---
    // Liste de tous les utilisateurs (ADMIN seulement)
    @GetMapping("/allUsers")
    public String viewAllUsers(Model model) {
        model.addAttribute("userList", userService.readAll());
        return "admin/user_list"; // Changé le chemin du template
    }

    // Voir le profil d'un utilisateur spécifique (ADMIN)
    @GetMapping("/allUsers/profil")
    public String displayUserDetails(@RequestParam("id") long id, Model model) {
        Utilisateur user = userService.getUserById(id);
        model.addAttribute("user", user);
        return "admin/view_user_profile"; // Changé le chemin du template
    }

    // Désactiver un utilisateur (ADMIN)
    @GetMapping("/allUsers/deactivate")
    public String deactivateUser(@RequestParam("id") long id,
                                 RedirectAttributes redirectAttributes) {
        this.userService.eliminationProfil(id);
        redirectAttributes.addFlashAttribute("success", "Utilisateur désactivé avec succès !");
        return "redirect:/utilisateur/allUsers";
    }

    // Suppression définitive (ADMIN)
    @GetMapping("/allUsers/delete")
    public String deleteUserPermanent(@RequestParam("id") long id,
                                      RedirectAttributes redirectAttributes) {
        userService.permanentDeleteUser(id);
        redirectAttributes.addFlashAttribute("success", "Utilisateur supprimé définitivement !");
        return "redirect:/utilisateur/allUsers";
    }

    @GetMapping("/mesVente")
    public String voirMesVentes(@RequestParam("id") long id, Model model) {
            List<ArticleVendu> mesVentesPassee = articleVenduManager.mesVentePassee(id);
            model.addAttribute("mesVentesPassee", mesVentesPassee);



            return "view_user_vente";
        }

    @GetMapping("/upload")
    public String listUploadedFiles(Model model) {

        model.addAttribute("files", storageManager.loadAll().map(
                        path ->
                                MvcUriComponentsBuilder.fromMethodName(UtilisateurController.class,
                                        "serveFile",
                                        path.getFileName().toString()).build().toUri().toString())
                .collect(Collectors.toList()));
        return "uploadForm";
    }

    @GetMapping("/file/{filename:.+}")
    @ResponseBody
    public ResponseEntity<Resource> showImage(@PathVariable String filename){

        Resource resource = storageManager.loadAsResource(filename);

        if(resource == null || !resource.exists()) {
            return ResponseEntity.notFound().build();

        }
        //DETECTION AUTOMATIQUE DU TYPE MIME
        MediaType mediaType = MediaType.IMAGE_JPEG;//
        try{
            String contentype = Files.probeContentType(resource.getFile().toPath());
            if (contentype != null) {
                mediaType = MediaType.parseMediaType(contentype);
            }
        }catch (IOException e){
            e.printStackTrace();
        }


        return  ResponseEntity.ok()
                .contentType(mediaType)
                .body(resource);
    }

    @PostMapping("/user/upload")
    public String chargerImageUtilisateur (@RequestParam("file") MultipartFile file,
                                    RedirectAttributes redirectAttributes){
        storageManager.store(file);
        redirectAttributes.addFlashAttribute("message",
                "Votre fichier a été téléchargé avec succès" + file.getOriginalFilename() + "!");

        return "view_user_profile";
    }
    @GetMapping("/images/{filename}")
    public Resource getImage (@PathVariable String filename){
        Resource resource = storageManager.loadAsResource(filename);
        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(resource).getBody();
    }

    @ExceptionHandler(StorageFileNotFoundException.class)
    public ResponseEntity<?>
    handleStorageFileNotFound(StorageFileNotFoundException exc) {
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/article/add")
    public String addArticle(Model model, ArticleVendu articleVendu, Categorie categorie){
        model.addAttribute("article", new ArticleVendu());
        model.addAttribute("listeCategorie", categorieManager.voirLesCategories());
        return"add_article";
    }


    @PostMapping("/article/create")
    public String createArticle(
            @Valid @ModelAttribute("article") ArticleVendu article,
            @RequestParam("id_categorie") Long id_categorie,
            @RequestParam("dateDebutEnchere") LocalDate dateDebutEnchere,  // ✓ Correspond au HTML
            @RequestParam("dateFinEnchere") LocalDate dateFinEnchere,
            @RequestParam("description")String description,
            @RequestParam("miseAPrix")long miseAPrix,
            BindingResult bindingResult,
            Utilisateur user,
            Model model,
            Authentication authentication) {
        getCurrentUser(user.getId_utilisateur());

        if (bindingResult.hasErrors()) {
            model.addAttribute("listeCategorie", categorieManager.voirLesCategories());
            return "add_article";  // Retournez la même page que le GET
        }

        // Récupérer et associer la catégorie
        Categorie categorie = categorieManager.trouverCategorieParId(id_categorie);
        article.setCategorie(categorie);

        // Définir les dates
        article.setDateDebutEnchere(dateDebutEnchere);
        article.setDateFinEnchere(dateFinEnchere);
        article.setDescription(description);
        article.setMiseAPrix(miseAPrix);

        // Sauvegarder l'article
        articleVenduManager.ajouterArticleVendu(article);

        return "redirect:/";
    }
    }


