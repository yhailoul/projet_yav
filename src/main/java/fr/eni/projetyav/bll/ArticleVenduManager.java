package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.ArticleVendu;

import java.util.List;

public interface ArticleVenduManager {

    //par Yasmine car seul un connecté peut ajouter
//    void ajouterArticleVendu(ArticleVendu articleVendu);

//    je sais pas si y'a besoin d'avoir une liste d'articles
    List<ArticleVendu> voirArticleVenduParId (long id);

    //l'utilisateur cherche pour annuler vente?
    ArticleVendu chercherArticleVendu(long id);

    ArticleVendu chercherArticleVenduNom();



}
