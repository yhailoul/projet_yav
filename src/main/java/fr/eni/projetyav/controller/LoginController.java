package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.UtilisateurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {
    public LoginController(UtilisateurService userService) {
        this.userService = userService;
    }

    UtilisateurService userService;

    @GetMapping("/login")
    public String displayLogin() {
        return "login";
    }
    @PostMapping("/login")
    public String loginToHomepage(@RequestParam String pseudo, @RequestParam String password){
        String mdp = userService.hashPassword(password);
        if(userService.verifyHashedPassword(mdp,password)){
            return "redirect:/";
        }
        else{
            return "/login";
        }
    }


    //déconnexion de la session automatique après 5 minutes
    @GetMapping("/session-expiree")
    public String sessionExpired (RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("error","Session Expirée, veuillez vous reconnecter. ");
        return "redirect:/login";
    }
}