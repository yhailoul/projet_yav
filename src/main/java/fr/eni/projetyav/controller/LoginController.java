package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.UtilisateurService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {
    public LoginController(UtilisateurService userService) {
        this.userService = userService;
    }

    UtilisateurService userService;

    @GetMapping("/login")
//    public String DisplayLogin(){
//    // // JE METS EN COMMENTAIRE POUR TESTER
//    public String DisplayLogin(@RequestParam String password, @RequestParam String storedHashedPassword, RedirectAttributes redirectAttributes) {
//        boolean isMatch = userService.verifyHashedPassword(password, storedHashedPassword);
//        if (isMatch) {
//            redirectAttributes.addFlashAttribute("success", "Connexion réussie !");
//        } else {
//            redirectAttributes.addFlashAttribute("error", "Mot de passe incorrect, veuillez réessayer.");
//        }

        public String displayLogin () {
            return "login";
        }

        //déconnexion de la session automatique après 5 minutes
        @GetMapping("/session-expiree")
        public String sessionExpired (RedirectAttributes redirectAttributes){
            redirectAttributes.addFlashAttribute("error", "Session Expirée, veuillez vous reconnecter. ");
            return "redirect:/login";
        }
    }
