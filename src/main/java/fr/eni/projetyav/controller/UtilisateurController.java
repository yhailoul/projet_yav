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
    public String newUser (Model model, Utilisateur user) {
        model.addAttribute("user", new Utilisateur());
        return "signup_page";
    }

    @PostMapping("/utilisateur/register")
    public String signUpUser (@Valid @ModelAttribute("utilisateur") Utilisateur user, BindingResult binding, Model model){
        if (binding.hasErrors){
            return "signup_page";
        }
        if(utilisateurService.notUniquePseudo(user.getPseudo())>0){
            model.addAttribute("errorPseudo","Ce pseudo est déjà utilisé");
        return "signup_page";
        }

        if(utilisateurService.notUniqueEmail(user.getEmail())>0){
            model.addAttribute("errorEmail","Cette adresse mail est déjà utilisée");
            return "signup_page";
        }
        this.userService.insertionProfilDansBDD(user);
        return "redirect:/";
    }

//@GetMapping ("/")
//public String home(Authentication authentication, Model model){
//        if (authentication != null && authentication.isAuthenticated()){
//            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
//            model.addAttribute("utilisateur", userDetails.getUtilisateur());
//        }
//        return "redirect:/"
//}

//visualisation de son propre profil, il faut être connecté.
    @GetMapping("/utilisateur/profil")
    public String displayUser(Authentification authentification, Model model) {
        if (authentification !=null){
            CustomUserDetails userDetails = (CustomUserDetails) authentification.getPrincipal();
            model.addAttribute("utilisateur",userDetails.getUtilisateur());
            return "view_user_profile";
        }
        Utilisateur user = userService.getUserById(id);
        model.addAttribute("user",user);
        return "redirect:/login"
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
//modification mot de passe utilisateurs
@GetMapping("/utilisateur/passwordOubliee")
public String afficherFormulaireNouveauMdp(Model model) {
    // Si tu veux, tu peux ajouter un objet vide pour binder un formulaire
    model.addAttribute("nouveauMotDePasse", "");
    return "modification_password"; // nom du template HTML
}

    @PostMapping("/utilisateur/mdpOubliee")
    public String enregistrerNouveauMdp(@RequestParam("pseudo") String pseudo,
                                        @RequestParam("nouveauMotDePasse") String nouveauMotDePasse,
                                        Model model) {

        Utilisateur utilisateur = utilisateurService.getByPseudo(pseudo);
        if (utilisateur == null) {
            model.addAttribute("erreur", "Aucun utilisateur avec ce pseudo");
            return "modification_password";
        }

        utilisateur.setMotDePasse(nouveauMotDePasse);
        userService.modificationMdpOublie(utilisateur);

        model.addAttribute("message", "Mot de passe modifié. Vous pouvez vous connecter.");
        return "redirect:/login"; // ou une page de succès
    }

//visualisation de tous les profils QUE POUR L'admin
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

    @GetMapping("/utilisateur/allUsers/deactivate")
    public String deleteUser(@RequestParam("id") long id, RedirectAttributes redirectAttributes ) {
        redirectAttributes.addFlashAttribute("success", "Compte éliminé avec succès !");
        this.userService.eliminationProfil(id);
        return "redirect:/";
    }


}
