package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Retrait;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Profile("dev")
@Repository
public class RetraitRepositorySql implements  RetraitRepository{
    @Override
    public void ajouterRetrait(Retrait retrait) {

    }

    @Override
    public Retrait getRetraitById(long id) {
        return null;
    }
}
