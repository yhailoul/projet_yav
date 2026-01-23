package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.UtilisateurRepository;
import org.springframework.stereotype.Service;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    UtilisateurRepository utilisateurRepository;

    public UtilisateurServiceImpl(UtilisateurRepository utilisateurRepository) {
        super();
        this.utilisateurRepository = utilisateurRepository;
    }
    @Override
    public Boolean utilisateurExiste(String pseudo, String mot_de_passe) {
        Utilisateur user = this.utilisateurRepository.seConnecter(pseudo, mot_de_passe);
       //je cherche à voir si l'utilisateur existe dans ma BDD pour pouvoir par la suite confirmer sa connexion
        if (user != null && user.getMotDePasse().equals(mot_de_passe)) {
            return true;
        }
        return false;
    }
    @Override
    public void CanInsertUserIntoDb(Utilisateur utilisateur){
        //test de validité de l'utilisateur créé.
        String pseudoRegEx = "^[a-zA-Z0-9]+$"; //regex alphanumérique
        String nomEtPrenomRegEx="^[a-zA-ZÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖØÙÚÛÜÝàáâãäåæçèéêëìíîïðñòóôõöøùúûüýÿ]+$"; //regex pour alphabet français
        String mailRegEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        String rueRegEx = "^[a-zA-ZÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖØÙÚÛÜÝàáâãäåæçèéêëìíîïðñòóôõöøùúûüýÿ,]+$"; //regex pour alphabet français prenant en considération les virgules
        String villeRegEx ="^[a-zA-ZÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖØÙÚÛÜÝàáâãäåæçèéêëìíîïðñòóôõöøùúûüýÿ-]+$"; //regex pour alphabet français qui prend en considération les tirets.
        if(
        (utilisateur.getPseudo().matches(pseudoRegEx)&&
        utilisateur.getNom().matches(nomEtPrenomRegEx))&&
        (utilisateur.getPrenom().matches(nomEtPrenomRegEx)&&
        utilisateur.getEmail().matches(mailRegEX))&&
        (utilisateur.getRue().matches(rueRegEx)&&
        utilisateur.getVille().matches(villeRegEx))
         ) {
            //insertion de l'utilisateur que si ce qu'il a été saisi respectent les différentes regex
            this.utilisateurRepository.creerCompte(utilisateur);
        }

    }
}
