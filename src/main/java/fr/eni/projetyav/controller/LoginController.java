package fr.eni.projetyav.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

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
}