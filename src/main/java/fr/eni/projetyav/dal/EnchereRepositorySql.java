package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.bo.Utilisateur;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;

@Profile("dev")
@Primary
@Repository
public class EnchereRepositorySql implements EnchereRepository{

    //LES FONCTIONS SONT A IMPLEMENTER CORRECTEMENT ;)

//    //JE SAIS PAS SI LES FONCTIONS ONT LEUR PLACE ICI OU DANS BLL IMPL
    public void proposerEnchere(long id_enchere, Utilisateur utilisateur, long montantEnchere){
        //propose prix en point > prix actuel ET si comptepoints ne finit pas dans le négatif
        //if encheres possible { crédit débité au montant proposé}
        //AND meilleur encherisseur/utilisateur précédent re-crédité de sa derniere proposition

        //double nouvelleProposition;
        //double propositionActuelle;
        // if (nouvelleProposition > propositionActuelle) AND (nouvelleProposition <= utilisateur.getCredit()){
        //utilisateur.getCredit()= utilisateur.getCredit() - nouvelleProposition;
//        propositionActuelle.getUtilisateur()

    }
    @Override
    public List<Enchere> voirToutesLesEncheres() {
        return List.of();
    }

    @Override
    public List<Enchere> listeEncheresEnCours(String nomArticle, Long id_categorie) {
        return List.of();
    }


    @Override
    public void creerEnchere(Enchere enchere) {
        //l'enchere doit se créer dès la mise en ligne de l'article
        //deux enchères ne doivent pas avoir le même id article
        //la date ne doit pas être antérieure à la date du jour

    }

    @Override
    public Enchere trouverEnchereParId(long id) {
        return null;
    }

    @Override
    public void modifEnchere(Enchere enchere) {

    }

    @Override
    public void supprimerEnchere(long id) {

    }


}
