package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.UtilisateurService;
import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.config.CustomUserDetails;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/utilisateur")
public class UtilisateurController {

    private final UtilisateurService userService;

    public UtilisateurController(UtilisateurService userService) {
        this.userService = userService;
    }

    // Méthode utilitaire pour récupérer l'utilisateur connecté
    private Utilisateur getCurrentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }

        // Récupère le CustomUserDetails de Spring Security
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        // Retourne ton objet Utilisateur
        assert userDetails != null;
        return userDetails.getUtilisateur();
    }

    // Inscription de l'utilisateur
    @GetMapping("/inscription")
    public String newUser(Model model) {
        model.addAttribute("user", new Utilisateur());
        return "signup_page";
    }

    @PostMapping("/register")
    public String signUpUser(@Valid @ModelAttribute("user") Utilisateur user,
                             BindingResult bindingResult,
                             Model model) {

        if (bindingResult.hasErrors()) {
            return "signup_page";
        }

        try {
            if (userService.utilisateurExiste(user.getPseudo())) {
                model.addAttribute("errorPseudo", "Ce pseudo est déjà utilisé");
                return "signup_page";
            }
            if (userService.emailUtilisee(user.getEmail())) {
                model.addAttribute("errorEmail", "Cette adresse mail a déjà été utilisée");
                return "signup_page";
            }

            this.userService.insertionProfilDansBDD(user);

        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "signup_page";
        }

        return "redirect:/login?registered=true"; // Redirige vers la page de login
    }

    // Vue du profil de l'utilisateur connecté
    @GetMapping("/profil")
    public String profile(Authentication authentication, Model model) {
        Utilisateur currentUser = getCurrentUser(authentication);

        if (currentUser == null) {
            return "redirect:/login";
        }

        // Recharge l'utilisateur depuis la BDD pour avoir les données à jour
        Utilisateur userFromDb = userService.getUserById(currentUser.getId_utilisateur());
        model.addAttribute("utilisateur", userFromDb);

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

        try {
            // Vérifier si le pseudo a changé et s'il est déjà pris
            if (!user.getPseudo().equals(currentUser.getPseudo()) &&
                    userService.utilisateurExiste(user.getPseudo())) {
                model.addAttribute("errorPseudo", "Ce pseudo est déjà utilisé");
                return "modification_profil";
            }

            // Vérifier si l'email a changé et s'il est déjà pris
            if (!user.getEmail().equals(currentUser.getEmail()) &&
                    userService.emailUtilisee(user.getEmail())) {
                model.addAttribute("errorEmail", "Cette adresse mail est déjà utilisée");
                return "modification_profil";
            }

            this.userService.modificationProfil(user);

        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors de la mise à jour: " + e.getMessage());
            return "modification_profil";
        }

        return "redirect:/utilisateur/profil?updated=true";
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
}