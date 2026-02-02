package fr.eni.projetyav.controller;


import fr.eni.projetyav.bll.UtilisateurService;
import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.config.CustomUserDetails;
import jakarta.validation.Valid;
import jdk.jshell.execution.Util;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class UtilisateurController  {

    UtilisateurService userService;

    public UtilisateurController(UtilisateurService userService) {
        this.userService = userService;
    }
//page d'accueil

//inscription de l'utilisateur
    @GetMapping("/utilisateur/inscription")
    public String newUser (Model model) {
        model.addAttribute("user", new Utilisateur());
        return "signup_page";
    }

    @PostMapping("/utilisateur/register")
    public String signUpUser (@ModelAttribute("utilisateur") Utilisateur user, Model model){

        if(userService.utilisateurExiste(user.getPseudo())){
            model.addAttribute("errorPseudo", "ce pseudo est déjà utilisé");
            return "signup_page";
        }
        if(userService.emailUtilisee(user.getEmail())) {
            model.addAttribute("errorEmail", "cette adresse mail a déjà été utilisée");
            return "signup_page";
        }

        this.userService.insertionProfilDansBDD(user);
        return "redirect:/";
    }

//visualisation de son propre profil, il faut être connecté.
    @GetMapping("/utilisateur/profil")

    public String profile(Authentication authentication, Model model) {
        if (authentication != null && authentication.getPrincipal() instanceof  CustomUserDetails) {
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            assert userDetails != null;
            model.addAttribute("currentUser", userDetails.getUtilisateur());
            //model.addAttribute("utilisateur", userService.utilisateurExiste(userDetails.getUsername()));
            return "view_user_profile";
        }
        return "redirect:/login";
    }
//    @GetMapping ("utilisateur/profil")
//    public String profileView(Model model, Utilisateur user){
//        model.addAttribute("utilisateur", user);
//        return "view_user_profile";
//    }

//modification de son propre profil

    @GetMapping("/utilisateur/modificationProfil")
    public String modificationProfil (Model model, Utilisateur utilisateur,RedirectAttributes redirectAttributes){
        model.addAttribute("utilisateur",utilisateur);
        redirectAttributes.addFlashAttribute("success","Compte modifié avec succès !");
        return "modification_profil";
    }

    @PostMapping("/utilisateur/update")
    public String updateUserProfile (@ModelAttribute ("utilisateur") Utilisateur user) {
        String hashedPassword = userService.hashPassword(user.getPassword());
            this.userService.modificationProfil(user);
    return "redirect:/utilisateur/profil";
    }
//suppression du compte
    @GetMapping("/utilisateur/delete")
    public String deleteUser(@RequestParam("id") long id, RedirectAttributes redirectAttributes ) {
        redirectAttributes.addFlashAttribute("success", "Compte éliminé avec succès !");
        this.userService.eliminationProfil(id);
        return "redirect:/";
    }
    @GetMapping("/utilisateur/allUsers")
    public String viewAllUsers (Model model) {
        model.addAttribute("userList",userService.readAll());
        return "view_user_profile";
    }
    @GetMapping("/utilisateur/allUsers/profil")
    public String displayUserDetails (@RequestParam("id_utilisateur") long id_utilisateur, Model model) {
        Utilisateur user = userService.getUserById(id_utilisateur);
        model.addAttribute("user",user);
        return "view_user_profile";
    }
    @GetMapping("/utilisateur/allUsers/deactivate")
    public String deactivateUser(@RequestParam("id") long id, RedirectAttributes redirectAttributes ) {
        redirectAttributes.addFlashAttribute("success", "Compte éliminé avec succès !");
        this.userService.eliminationProfil(id);
        return "redirect:/";
    }
    @GetMapping("/utilisateur/allUsers/delete")
    public String deleteUserPermanent(@RequestParam(name="id_utilisateur")long id_utilisateur, Model model) {
    userService.permanentDeleteUser(id_utilisateur);
    return "redirect:/utilisateur/inscription";
    }


}
