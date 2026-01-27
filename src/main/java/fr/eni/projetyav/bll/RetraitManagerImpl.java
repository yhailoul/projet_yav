package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Retrait;
import fr.eni.projetyav.dal.RetraitRepository;
import org.springframework.stereotype.Service;

@Service
public class RetraitManagerImpl implements RetraitManager {

    RetraitRepository retraitRepository;

    public RetraitManagerImpl(RetraitRepository retraitRepository) {
        this.retraitRepository = retraitRepository;
    }


    @Override
    public void ajouterRetrait(Retrait retrait) {
        this.retraitRepository.ajouterRetrait(retrait);
    }

    @Override
    public Retrait getRetraitById(long id) {
        return this.retraitRepository.getRetraitById(id);    }
}
