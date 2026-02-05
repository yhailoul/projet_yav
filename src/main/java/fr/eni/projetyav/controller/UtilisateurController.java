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
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/utilisateur")
public class UtilisateurController {

    private final UtilisateurService userService;
    private final ArticleVenduManager articleVenduManager;
    private final CategorieManager categorieManager;


    public UtilisateurController(UtilisateurService userService, ArticleVenduManager articleVenduManager, UtilisateurService utilisateurService, CategorieManager categorieManager) {
        this.userService = userService;
        this.articleVenduManager = articleVenduManager;
        this.categorieManager = categorieManager;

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

        String getUserByUserName = userDetails.getUsername();
        return userService.trouverParPseudo(getUserByUserName);
    }

    // Inscription de l'utilisateur
    @GetMapping("/inscription")
    public String newUser(Model model) {

        Utilisateur user = new Utilisateur();
        user.setPseudo("pseudo123");
        user.setEmail("test@test.com");
        user.setTelephone("606060606");
        user.setVille("rennes");
        user.setRue("1, rue de paris");
        user.setCodePostal(35000);
        user.setNom("nom");
        user.setPrenom("prenom");


        model.addAttribute("user", user);
        return "signup_page";
    }

    @PostMapping("/register")
    public String signUpUser(@ModelAttribute("user") Utilisateur user,/*
                             BindingResult bindingResult,*/ @RequestParam("confirmation") String confirmation){
        /*if (bindingResult.hasErrors()) {
            return "signup_page";
        }*/

        if(!confirmation.equals(user.getPassword())){
            return "signup_page";
        }
        this.userService.insertionProfilDansBDD(user);


        return "redirect:/";
    }

//pour voir son propre profil
    @GetMapping("/profil")
    public String profile(Utilisateur user, Model model, Authentication authentication) {

        long user1 = getCurrentUser(authentication).getId_utilisateur();
        Utilisateur utilisateur = userService.getUserById(user1);
        model.addAttribute("utilisateur", utilisateur);

        return "view_user_profile";
    }
//pour voir le profil des autres
    @GetMapping("/profilDetails")
    public String viewOthersProfile (Utilisateur user, Model model){
        long id = user.getId_utilisateur();
        Utilisateur utilisateur = userService.getUserById(id);
        model.addAttribute("utilisateur",utilisateur);
        return"view_other_users_profile";
    }

// Modification de son propre profil
    @GetMapping("/modificationProfil")
    public String modificationProfil(Authentication authentication, Model model) {
        Utilisateur currentUser = getCurrentUser(authentication);

        if (currentUser == null) {
            return "redirect:/login";
        }

        model.addAttribute("utilisateur", currentUser);

        return "modification_profil";
    }

    @PostMapping("/update")
    public String updateUserProfile(/*@Valid*/ @ModelAttribute("utilisateur") Utilisateur utilisateur,
                                    /*BindingResult bindingResult,*/
                                    Authentication authentication) {

//        if (bindingResult.hasErrors()) {
//            return "modification_profil";
//        }
        Utilisateur currentUser = getCurrentUser(authentication);

        if (currentUser == null) {
            return "redirect:/login";
        }
        currentUser.setNom(utilisateur.getNom());
        currentUser.setPrenom(utilisateur.getPrenom());
        currentUser.setPseudo(utilisateur.getPseudo());
        currentUser.setEmail(utilisateur.getEmail());
        currentUser.setTelephone(utilisateur.getTelephone());
        currentUser.setRue(utilisateur.getRue());
        currentUser.setCodePostal(utilisateur.getCodePostal());
        currentUser.setVille(utilisateur.getVille());
        currentUser.setPassword(utilisateur.getPassword());

        this.userService.modificationProfil(currentUser);
        return "redirect:/utilisateur/profil";
    }

    // Suppression de son propre compte
    @GetMapping("/delete")
    public String deleteUser(Authentication authentication,
                             RedirectAttributes redirectAttributes, HttpSession session) {

        Utilisateur currentUser = getCurrentUser(authentication);

        if (currentUser == null) {
            return "redirect:/login";
        }

        this.userService.eliminationProfil(currentUser.getId_utilisateur());

        // Invalider la session après suppression
        SecurityContextHolder.clearContext();
        session.invalidate();

        redirectAttributes.addFlashAttribute("success", "Compte supprimé avec succès !");
        return "redirect:/";
    }



    // --- ADMIN SECTION ---
    // Liste de tous les utilisateurs (ADMIN seulement)
    @GetMapping("/allUsers")
    public String viewAllUsers(Model model) {
        model.addAttribute("userList", userService.readAll());
        return "view_user_profile"; // Changé le chemin du template
    }

    // Voir le profil d'un utilisateur spécifique (ADMIN)
    @GetMapping("/allUsers/profil")
    public String displayUserDetails(@RequestParam("id") long id, Model model) {
        Utilisateur user = userService.getUserById(id);
        model.addAttribute("user", user);
        return "view_user_profile"; // Changé le chemin du template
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
    public String voirMesVentes(Authentication authentication, Model model){
        Utilisateur currentUser = getCurrentUser(authentication);

        if(currentUser == null){
            return "redirect:/login";
        }

        long userId = currentUser.getId_utilisateur();

        System.out.println("=== AFFICHAGE MES VENTES ===");
        System.out.println("User ID: " + userId);

        List<ArticleVendu> mesVentePassee = articleVenduManager.mesVentePassee(userId);
        System.out.println("Ventes passées: " + mesVentePassee.size());

        List<ArticleVendu> mesVenteEnCours = articleVenduManager.mesVenteEnCours(userId);
        System.out.println("Ventes en cours: " + mesVenteEnCours.size());

        List<ArticleVendu> mesVenteFuture = articleVenduManager.mesVenteFuture(userId);
        System.out.println("Ventes futures: " + mesVenteFuture.size());
        System.out.println("============================");

        model.addAttribute("mesVentePassee", mesVentePassee);
        model.addAttribute("mesVenteEnCours", mesVenteEnCours);
        model.addAttribute("mesVenteFuture", mesVenteFuture);
        model.addAttribute("currentUser", currentUser);

        return "view_user_vente";
    }


    @GetMapping("/article/add")
    public String addArticle(Model model, ArticleVendu articleVendu, Categorie categorie){
        model.addAttribute("article", new ArticleVendu());
        model.addAttribute("listeCategorie", categorieManager.voirLesCategories());
        return"add_article";
    }

    @PostMapping("/article/create")
    public String createArticle(@ModelAttribute("article") ArticleVendu articleVendu,
                                @RequestParam("id_categorie") Long id_categorie,
                                Authentication authentication,
                                Model model){

        Utilisateur currentUser = getCurrentUser(authentication);

        if(currentUser == null){
            return "redirect:/login";
        }

        // LOG POUR DEBUG
        System.out.println("=== CRÉATION ARTICLE ===");
        System.out.println("Utilisateur ID: " + currentUser.getId_utilisateur());
        System.out.println("Nom article: " + articleVendu.getNomArticle());
        System.out.println("Date début: " + articleVendu.getDateDebutEnchere());
        System.out.println("Date fin: " + articleVendu.getDateFinEnchere());
        System.out.println("Catégorie ID: " + id_categorie);

        // Validation de la date
        if(articleVendu.getDateFinEnchere().isBefore(articleVendu.getDateDebutEnchere())){
            model.addAttribute("error", "La date de fin doit être après la date de début");
            model.addAttribute("listeCategorie", categorieManager.voirLesCategories());
            return "add_article";
        }

        articleVendu.setId_utilisateur(currentUser.getId_utilisateur());

        Categorie categorie = categorieManager.trouverCategorieParId(id_categorie);
        articleVendu.setCategorie(categorie);

        articleVenduManager.ajouterArticleVendu(articleVendu);

        System.out.println("Article créé avec ID: " + articleVendu.getId_article());
        System.out.println("========================");

        return "redirect:/utilisateur/mesVente";


    }

    @GetMapping("/article/view")
    public String displayArticle(
            @RequestParam(name="id_categorie", required=false) Integer id_categorie,
            @RequestParam(name="nomArticle", required=false) String nomArticle,
            Model model) {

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



        return "view_article";
    }

//

}