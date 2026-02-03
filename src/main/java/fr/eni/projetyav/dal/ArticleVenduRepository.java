package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.ArticleVendu;

import java.util.List;

public interface ArticleVenduRepository {

    //    je sais pas si y'a besoin d'avoir une liste d'articles
    List<ArticleVendu> voirArticleVendu ();

    //l'utilisateur cherche pour annuler vente?
    ArticleVendu chercherArticleVendu(long id);

    //je suis pas sûre si on doit chercher un article ou une enchère
    ArticleVendu chercherArticleVenduNom(String nomArticle);

    List<ArticleVendu> chercherArticleVenduNom();


    List<ArticleVendu> chercherArticleVenduCategorie(Integer id_categorie);

    List<ArticleVendu> chercherVenteEnCours();


    //la date ne doit pas être antérieure à la date du jour
    //je ne sais pas si on doit ajouter un article + une enchere
    void ajouterArticleVendu(ArticleVendu articleVendu);

    void modifArticleVendu(ArticleVendu articleVendu);

    //si on supprime l'article, l'enchere s'efface on cascade?
    void supprimerArticleVendu(long id);
}
