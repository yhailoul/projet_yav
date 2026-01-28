package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Retrait;

public interface RetraitManager {
    // ajouter un retrait quand le vendre creer le produit
    void ajouterRetrait (Retrait retrait);

    // trouvé le retarit par id
    Retrait getRetraitById(long id);
}
