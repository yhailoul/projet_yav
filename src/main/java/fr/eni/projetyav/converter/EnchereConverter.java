package fr.eni.projetyav.converter;

import fr.eni.projetyav.bll.EnchereManager;
import fr.eni.projetyav.bo.Enchere;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class EnchereConverter implements Converter<String, Enchere> {

   EnchereManager enchereManager;

   public EnchereConverter (EnchereManager enchereManager){this.enchereManager = enchereManager;}

    @Override
    public Enchere convert(String idString) {
       long id = Long.parseLong(idString);
        return enchereManager.trouverEnchereParId(id);
    }
}
