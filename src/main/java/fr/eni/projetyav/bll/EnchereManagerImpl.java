package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.EnchereRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnchereManagerImpl implements EnchereManager {

    EnchereRepository enchereRepository;

    public EnchereManagerImpl(EnchereRepository enchereRepository) {this.enchereRepository = enchereRepository;}

    @Override
    public List<Enchere> voirToutesLesEncheres() {
        return this.enchereRepository.voirToutesLesEncheres();
    }

    @Override
    public void proposerEnchere(long id_enchere, Utilisateur utilisateur, long montantEnchere)
    {this.enchereRepository.proposerEnchere(id_enchere, utilisateur,montantEnchere);

    }

    @Override
    public Enchere trouverEnchereParId(long id) {
        return this.enchereRepository.trouverEnchereParId(id);
    }

    @Override
    public void modifEnchere(Enchere enchere) {
        this.enchereRepository.modifEnchere(enchere);
    }

    @Override
    public void supprimerEnchere(long id) {
        this.enchereRepository.supprimerEnchere(id);
    }
}
