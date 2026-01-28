package fr.eni.projetyav;

import fr.eni.projetyav.bo.ArticleVendu;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.dal.ArticleVenduRepository;
import fr.eni.projetyav.dal.CategorieRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class YavTestsVan {
    @Autowired
    CategorieRepository catrep;
    @Autowired
    ArticleVenduRepository artrep;



    @Test//test réussi
    void testCreateArticleVendu(){
        ArticleVendu art = new ArticleVendu(
                "Peluche", "peluche", LocalDate.of(2020,11,9), LocalDate.of(2020,11,10) , 1000,  new Categorie("Medical"));


    }


    @Test
    void testCreateEnchere(){
        Enchere enchere = new Enchere();
    }
}
