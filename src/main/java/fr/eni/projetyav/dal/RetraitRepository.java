package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Retrait;

public interface RetraitRepository {
    // ajoute la méthode ajouterRetrait
    void ajouterRetrait(Retrait retrait);
    // ajoute la méthode recuperer un retrait byId
    Retrait getRetraitById(long id);
}
