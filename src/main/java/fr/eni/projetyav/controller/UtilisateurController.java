package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.UtilisateurService;
import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UtilisateurController {
    UtilisateurService utlisateurService;

    // injection du UtilisateurService
    public UtilisateurController(UtilisateurService utlisateurService) {
        this.utlisateurService = utlisateurService;
    }

    // on affiche la page d'inscription getMapping
    @GetMapping("/inscription")
    public String afficherInscription(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        return "inscription"; // chemain vers templates/inscription.html
    }
    // on traite le formulaire getPost
    @PostMapping("/inscription")
    public String traiterInscription(@ModelAttribute Utilisateur utilisateur) {
    try {
        // on appel de la bll pour vérifier regex)
        this.utlisateurService.CanInsertUserIntoDb(utilisateur);

        // si ça marche, on redirige vers la page de connexion
        return "redirect:/seConnecter";
    } catch (Exception exception) {
        // si il y a une erreur on pourrait renvoyer vers le formulaire avec une erreur
        // Pour le moment on redirige simplement
        System.err.println("une erreur lors de l'inscription : " + exception.getMessage());
        return "redirect:/inscription/erreur";
    }
}


}
