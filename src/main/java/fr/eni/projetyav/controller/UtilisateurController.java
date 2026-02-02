package fr.eni.projetyav.controller;


import fr.eni.projetyav.bll.UtilisateurService;
import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.bo.Utilisateur;
import jdk.jshell.execution.Util;
import org.springframework.http.ResponseEntity;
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
    public String newUser (Model model, Utilisateur user,RedirectAttributes redirectAttributes) {
        model.addAttribute("user",user);
        //pour s'assurer que dès la saisie le mdp est haché
        String hashedPassword = userService.hashPassword(user.getMotDePasse());
        redirectAttributes.addFlashAttribute("success", "Compte crée avec succès !");
        return "signup_page";
    }

    @PostMapping("/utilisateur/register")
    public String signUpUser (@ModelAttribute("utilisateur") Utilisateur user, BindingResult binding, Model model){
        this.userService.insertionProfilDansBDD(user);
        return "redirect:/";
    }

//visualisation de son propre profil, il faut être connecté.
    @GetMapping("/utilisateur/profil")
    public String displayUser(@RequestParam("id") long id, Model model) {
        Utilisateur user = userService.getUserById(id);
        model.addAttribute("user",user);
        return "view_user_profile";

    }

//modification de son propre profil, j'ai des pb avec la fonction

    @GetMapping("/utilisateur/modificationProfil")
    public String modificationProfil (Model model, Utilisateur utilisateur,RedirectAttributes redirectAttributes){
        model.addAttribute("utilisateur",utilisateur);
        redirectAttributes.addFlashAttribute("success","Compte modifié avec succès !");
        return "modification_profil";
    }

    @PostMapping("/utilisateur/update")
    public String updateUserProfile (@ModelAttribute ("utilisateur") Utilisateur user) {
        String hashedPassword = userService.hashPassword(user.getMotDePasse());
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
        return "view_all_users";
    }
    @GetMapping("/utilisateur/allUsers/profil")
    public String displayUserDetails (@RequestParam("id_utilisateur") long id_utilisateur, Model model) {
        Utilisateur user = userService.getUserById(id_utilisateur);
        model.addAttribute("user",user);
        return "view_user_profile";
    }

    @GetMapping("/utilisateur/allUsers/delete")
    public String deleteUserPermanent(@RequestParam(name="id_utilisateur")long id_utilisateur, Model model) {
    userService.permanentDeleteUser(id_utilisateur);
    return "redirect:/utilisateur/inscription";
    }


}
