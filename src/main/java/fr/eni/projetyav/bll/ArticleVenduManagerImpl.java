package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.dal.ArticleVenduRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ArticleVenduManagerImpl implements ArticleVenduManager{
    ArticleVenduRepository articleVenduRepository;


    public ArticleVenduManagerImpl(ArticleVenduRepository articleVenduRepository)
    {this.articleVenduRepository = articleVenduRepository;}


    @Override
    public List<ArticleVendu> voirArticleVendu()
    { return this.articleVenduRepository.voirArticleVendu();
    }

    @Override
    public ArticleVendu chercherArticleVendu(long id)
    {
        return  this.articleVenduRepository.chercherArticleVendu(id);
    }


    public List<ArticleVendu> toutesMesVentes (long id){
    return  this.articleVenduRepository.toutesMesVentes(id);
}
    public List<ArticleVendu> mesVentePassee(long id){
        return  this.articleVenduRepository.mesVentePassee(id);
    }

    @Override
    public List<ArticleVendu> mesVenteEnCours(long id) {
        return  this.articleVenduRepository.mesVenteEnCours(id);
    }

    @Override
    public List<ArticleVendu> mesVenteFuture(long id) {
        return  this.articleVenduRepository.mesVenteFuture(id);
    }

    @Override
    public List<ArticleVendu> chercherVenteEnCours() {
        List<ArticleVendu> venteEnCours =
                articleVenduRepository.chercherVenteEnCours();
        return venteEnCours;
    }

    @Override
    public List <ArticleVendu> chercherArticleVenduNom(String nomArticle) {
        return articleVenduRepository.chercherArticleVenduNom(nomArticle);
    }

    @Override
    public List<ArticleVendu> chercherArticleVenduCategorie(Integer id_categorie) {
        List<ArticleVendu> parCategorie=
                articleVenduRepository.chercherArticleVenduCategorie(id_categorie);
        return parCategorie;
    }


//CUD PARCE QUE y'a TROP DE READ DONC READ D'UN COTE, CUD DE L'AUTRE
    @Override
    public void ajouterArticleVendu(ArticleVendu articleVendu) {
        this.articleVenduRepository.ajouterArticleVendu(articleVendu);
    }

    @Override
    public void modifArticleVendu(ArticleVendu articleVendu) {
        this.articleVenduRepository.modifArticleVendu(articleVendu);

    }

    @Override
    public void supprimerArticleVendu(long id) {
        this.articleVenduRepository.supprimerArticleVendu(id);

    }

//    @Override
//    public void verifierDates(LocalDateTime debut, LocalDateTime fin){
//        if(fin.isBefore(debut) || fin.isEqual(debut)){
//            throw new IllegalArgumentException(
//                    "La date de fin doit être ultérieure à la date de début"
//            );
//
//        }
//    }
}
