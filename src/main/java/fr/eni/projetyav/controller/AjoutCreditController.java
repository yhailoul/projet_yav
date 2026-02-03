package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.AjoutCreditService;
import fr.eni.projetyav.bll.UtilisateurService;
import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;  // ← IMPORT NOUVEAU
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

@Controller
@RequestMapping("/recompenses")
public class AjoutCreditController {

    AjoutCreditService ajoutCreditService;
    UtilisateurService userService;

    public AjoutCreditController(AjoutCreditService ajoutCreditService, UtilisateurService userService) {
        this.ajoutCreditService = ajoutCreditService;
        this.userService = userService;
    }

    @PostMapping("/quotidienne/cliquer")
    public String cliquerRecompense(Authentication authentication, RedirectAttributes redirectAttributes) {

        // 1. Récupérer l'utilisateur connecté (Spring Security User)
        if (authentication.getPrincipal() instanceof User) {
            User userDetails = (User) authentication.getPrincipal();
            String pseudo = userDetails.getUsername();  // pseudo de l'utilisateur

            // 2. Récupérer l'objet Utilisateur complet depuis ton service/repository
            Utilisateur utilisateur = userService.trouverParPseudo(pseudo);

            if (utilisateur != null) {
                Map<String, Object> result = ajoutCreditService.cliquerPourRecompense(utilisateur);

                if ((boolean) result.get("success")) {
                    redirectAttributes.addFlashAttribute("successMessage",
                            "✅ " + result.get("message") +
                                    " Vous avez gagné " + result.get("pointsGagnes") + " points !");
                    redirectAttributes.addFlashAttribute("pointsGagnes", result.get("pointsGagnes"));
                    redirectAttributes.addFlashAttribute("nouveauxCredits", result.get("nouveauxCredits"));
                } else {
                    redirectAttributes.addFlashAttribute("errorMessage", result.get("message"));
                }
            }
        }

        return "redirect:/utilisateur/profil";
    }
}
