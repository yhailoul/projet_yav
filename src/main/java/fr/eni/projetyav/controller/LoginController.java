package fr.eni.projetyav.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {

//    @GetMapping("/")
//    public String index() {
//        {return "index";}
//}
    @GetMapping("/login")
    public String DisplayLogin() {

        return "login";
    }

    //déconnexion de la session automatique après 5 minutes
    @GetMapping("/session-expiree")
    public String sessionExpired (RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("error","Session Expirée, veuillez vous reconnecter. ");
        return "redirect:/login";
    }
}