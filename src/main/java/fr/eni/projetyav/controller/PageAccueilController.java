package fr.eni.projetyav.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class PageAccueilController {
//pour que toutes les pages aient une page d'accueil commune

    @GetMapping("/")
    public String homepage(){
        return "index";
    }

}
