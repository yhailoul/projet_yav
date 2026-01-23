package fr.eni.projetyav.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginControllerMock {
    @GetMapping("/seConnecter");
    public String displayLogin()
    {return "seConnecter";}

}
