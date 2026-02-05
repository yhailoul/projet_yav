package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.ArticleVendu;

import java.time.LocalDateTime;
import java.util.List;

public interface ArticleVenduManager {


//JE LAISSE TOUT EN COMMENTAIRE, JE COMMENCE FINALLY PAR LA DAL
//    je sais pas si y'a besoin d'avoir une liste d'articles
    List<ArticleVendu> voirArticleVendu ();

    //l'utilisateur cherche pour annuler vente?
    ArticleVendu chercherArticleVendu(long id);

    //L'UTILISATEUR PEUT VOIR SES VENTE PASSEES, EN COURS ET FUTURES
    public List<ArticleVendu> toutesMesVentes(long id);
    public List<ArticleVendu> mesVentePassee(long id);
    public List<ArticleVendu> mesVenteEnCours(long id);
    public List<ArticleVendu> mesVenteFuture(long id);


//    //je suis pas sûre si on doit chercher un article ou une enchère
    List <ArticleVendu> chercherArticleVenduNom(String nomArticle);

    public List<ArticleVendu> chercherArticleVenduCategorie(Integer id_categorie);



    public List<ArticleVendu> chercherVenteEnCours();

    //je ne sais pas si on doit ajouter un article + une enchere
    void ajouterArticleVendu(ArticleVendu articleVendu);

    void modifArticleVendu(ArticleVendu articleVendu);

    //si on supprime l'article, l'enchere s'efface on cascade?
    void supprimerArticleVendu(long id);


    void verifierDates(LocalDateTime debut, LocalDateTime fin);
}
