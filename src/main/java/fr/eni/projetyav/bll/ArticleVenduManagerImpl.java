package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.dal.ArticleVenduRepository;
import org.springframework.stereotype.Service;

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
    public ArticleVendu chercherArticleVendu(long id) {
        return this.chercherArticleVendu(id);
    }

//    @Override
//    public ArticleVendu chercherArticleVenduNom(String nomArticle) {
//        return null;
//    }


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
}
