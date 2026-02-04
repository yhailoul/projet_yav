package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.ArticleVenduManager;
import fr.eni.projetyav.bll.UtilisateurService;
import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.bo.Utilisateur;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/utilisateur")
public class UtilisateurController {

    private final UtilisateurService userService;
    private final ArticleVenduManager articleVenduManager;


    public UtilisateurController(UtilisateurService userService, ArticleVenduManager articleVenduManager, UtilisateurService utilisateurService) {
        this.userService = userService;
        this.articleVenduManager = articleVenduManager;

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
    public String signUpUser(/*@Valid*/ @ModelAttribute("user") Utilisateur user/*,
                             BindingResult bindingResult,*/, @RequestParam("confirmation") String confirmation ){
        /*if (bindingResult.hasErrors()) {
            return "signup_page";
        }*/

        if(confirmation.equals(user.getPassword())){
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

    // Modification du profil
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

}