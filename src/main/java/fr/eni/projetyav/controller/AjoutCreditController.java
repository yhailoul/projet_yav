package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.RecompenseQuotidienneService;
import fr.eni.projetyav.config.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

@Controller
@RequestMapping("/recompenses")
public class AjoutCreditController {

    AjoutCreditService ajoutCreditService;

    public AjoutCreditController(AjoutCreditService ajoutCreditService) {
        this.ajoutCreditService = ajoutCreditService;
    }

    @PostMapping("/quotidienne/cliquer")
    public String cliquerRecompense(Authentication authentication, RedirectAttributes redirectAttributes) {
        if (authentication.getPrincipal() instanceof CustomUserDetails) {
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

            Map<String, Object> result = recompenseService.cliquerPourRecompense(userDetails.getUtilisateur());
//            Map<String, Object> result = ajoutCreditService.cliquerPourRecompense(userDetails.getUtilisateur()); peut être que ça marche mieux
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

        return "redirect:/utilisateur/profil";
    }
}