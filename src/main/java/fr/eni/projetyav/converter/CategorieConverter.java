package fr.eni.projetyav.converter;

import fr.eni.projetyav.bll.CategorieManager;
import fr.eni.projetyav.bo.Categorie;
import fr.eni.projetyav.dal.CategorieRepositorySql;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class CategorieConverter implements Converter<String, Categorie> {

   @Autowired
   private CategorieRepositorySql categorieRepositorySql;
   CategorieManager categorieManager;

   public CategorieConverter(CategorieManager categorieManager) {this.categorieManager = categorieManager;}

    @Override
    public Categorie convert(String idString) {
       long id= Long.parseLong(idString);
       return categorieManager.trouverCategorieParId(id);
    }
}
