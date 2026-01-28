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
public class UtilisateurController {

    UtilisateurService userService;

    public UtilisateurController(UtilisateurService userService) {
        this.userService = userService;
    }

//    @GetMapping("/")
//    public String afficherIndex(Model model) {
//        List<Enchere> listeEncheres = enchereManager.voirToutesLesEncheres();
//        model.addAttribute("listeEncheres", listeEncheres);
//        return "index";
//    }

    //pour tester
//@GetMapping("/")
//public String index() {return "index";}


//inscription de l'utilisateur
    @GetMapping("/utilisateur/inscription")
    public String newUser (Model model, Utilisateur user,RedirectAttributes redirectAttributes) {
        model.addAttribute("user",user);
        //pour s'assurer que dès la saisie le mdp est haché
        String hashedPassword = userService.hashPassword(user.getMotDePasse());
        redirectAttributes.addFlashAttribute("success", "Mot de passe modifié avec succès !");
        return "signup_page";
    }

    @PostMapping("/utilisateur/register")
    public String signUpUser (@ModelAttribute("utilisateur") Utilisateur user, BindingResult binding, Model model){
        this.userService.insertionProfilDansBDD(user);
        return "redirect:/xxxxxxx"; // techniquement c'est une erreur,
        // car il faut redirect vers la page d'accueil
    }

//visualisation de son propre profil
    @GetMapping("/utilisateur/profil")
    public String displayUser(@RequestParam("id") long id, Model model) {
        Utilisateur user = userService.getUserById(id);
        model.addAttribute("user",user);
        return "view_user_profile";

    }

//modification de son propre profil, j'ai des pb avec la fonction
//    @PostMapping("utilisateur/update")
//    public String updateUserProfile (@ModelAttribute ("utilisateur") Utilisateur user) {
//            this.userService.modificationProfil()
//
//    }

//modification du mot de passe
@GetMapping("/utilisateur/motdepasseoublie")
public String forgottenPassword(@ModelAttribute("userMotDePasse") Utilisateur user, RedirectAttributes redirectAttributes) {
        this.userService.modificationMdpOublie(user);

        redirectAttributes.addFlashAttribute("success", "Mot de passe modifié avec succès !");

        return "redirect:/utilisateur/profil";

}
//suppression du compte
    @GetMapping("/utilisateur/delete")
    public String deleteUser(@RequestParam("id") long id, RedirectAttributes redirectAttributes ) {
        redirectAttributes.addFlashAttribute("success", "Compte éliminé avec succès !");
        this.userService.eliminationProfil(id);
        return "redirect:/utilisateur/profil";
    }

}
