package fr.eni.projetyav.controller;

import fr.eni.projetyav.bll.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.swing.*;

@Controller
public class LoginController {

    @Autowired
    private UtilisateurService utilisateurService;

    @GetMapping("/login")
    public String DisplayLogin(@RequestParam String pseudo, @RequestParam String mot_de_passe) {
        //je pourrais me connecter que si l'utilisateur existe
        if(utilisateurService.utilisateurExiste(pseudo, mot_de_passe)){
            JFrame jFrame = new JFrame();
            JOptionPane.showMessageDialog(jFrame, "Bienvenue !");
        }
        //l'utilisateur n'existe pas alors l'écran devrait afficher un message d'erreur.
        //cf delftStack en cas de problèmes, pour l'affichage des fenêtres pop-up.
        else{
            JFrame jFrame = new JFrame();
            JOptionPane.showMessageDialog(jFrame, "mot de passe ou pseudo incorrect !");
        }
        return "login";
    }
}