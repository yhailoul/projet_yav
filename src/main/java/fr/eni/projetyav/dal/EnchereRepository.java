package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.stereotype.Repository;

import java.util.List;


public interface EnchereRepository {

    //    //l'utilisateur connecté ou pas y a accès
    List<Enchere> voirToutesLesEncheres();

    public List<Enchere> listeEncheresEnCours(String nomArticle, Long id_categorie);

    void proposerEnchere(long id_enchere, Utilisateur utilisateur, long montantEnchere);

    void creerEnchere(Enchere enchere);
    //l'enchere doit se créer dès la mise en ligne de l'article
    //deux enchères ne doivent pas avoir le même id article

    public Enchere trouverEnchereParId(long id);

    //possibilité de modifier jusqu'au début des enchères me semble t il
    void modifEnchere(Enchere enchere);

    //ou annulerVente? le nom du diagramme etat vente
    void supprimerEnchere(long id);
}
