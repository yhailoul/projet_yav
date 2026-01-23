package fr.eni.projetyav.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginControllerMock {

    @GetMapping("/")
    public String index() {
        {return "index";}
    }

//    @GetMapping("/seConnecter");
//    public String displayLogin() {
//        {
//            return "seConnecter";
//        }
//    }

}
