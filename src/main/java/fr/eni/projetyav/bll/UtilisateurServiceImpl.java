package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.UtilisateurRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    UtilisateurRepository utilisateurRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    @Override
    public String hashPassword(String rawPassword){
        return passwordEncoder.encode(rawPassword);
    }
    @Override
    public boolean verifyHashedPassword(String rawPassword, String hashedPassword){
        return passwordEncoder.matches(rawPassword,hashedPassword);
    }

    public UtilisateurServiceImpl(UtilisateurRepository utilisateurRepository) {
        super();
        this.utilisateurRepository = utilisateurRepository;
    }


    @Override
    public boolean emailUtilisee(String email){
        int user = this.utilisateurRepository.notUniqueEmail(email);
        if (user>0){
            return true;
        }
        return false;
    }

    @Override
    public boolean utilisateurExiste(String pseudo) {
        Utilisateur user = this.utilisateurRepository.findByPseudo(pseudo);
        if (user != null) {
            return true;
        }
        return false;
    }
    @Override
    public Utilisateur getUserById(long id){
        Utilisateur user = this.utilisateurRepository.findById(id);
        if (user != null && user.getId_utilisateur()==id) {
            return user;
        }
        return null;
    }

    @Override
    public void insertionProfilDansBDD(Utilisateur utilisateur){
        //test de validité de l'utilisateur créé.
        String pseudoRegEx = "^[a-zA-Z0-9]+$"; //regex alphanumérique
        //String nomEtPrenomRegEx="^[a-zA-ZÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖØÙÚÛÜÝàáâãäåæçèéêëìíîïðñòóôõöøùúûüýÿ]+$"; //regex pour alphabet français
        String mailRegEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
       // String rueRegEx = "^[a-zA-ZÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖØÙÚÛÜÝàáâãäåæçèéêëìíîïðñòóôõöøùúûüýÿ,]+$"; //regex pour alphabet français prenant en considération les virgules
       // String villeRegEx ="^[a-zA-ZÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖØÙÚÛÜÝàáâãäåæçèéêëìíîïðñòóôõöøùúûüýÿ-]+$"; //regex pour alphabet français qui prend en considération les tirets.
        if(
        (utilisateur.getPseudo().matches(pseudoRegEx)&&
        //utilisateur.getNom().matches(nomEtPrenomRegEx))&&
        (//utilisateur.getPrenom().matches(nomEtPrenomRegEx)&&
        utilisateur.getEmail().matches(mailRegEX))//&&
//        (utilisateur.getRue().matches(rueRegEx)&&
//        utilisateur.getVille().matches(villeRegEx))
         )){
            //insertion de l'utilisateur que si ce qu'il a été saisi respectent les différentes regex
            this.utilisateurRepository.creerCompte(utilisateur);
        }

    }

    @Override
    public void modificationProfil(Utilisateur utilisateur){
        utilisateurRepository.miseAJourDuCompte(utilisateur);
    }

    @Override
    public boolean verifierMotDePasse(String pseudo, String mdp) {
        Utilisateur utilisateur = utilisateurRepository.findByPseudo(pseudo);
        if (utilisateur == null) {
            return false;
        }
        return passwordEncoder.matches(mdp, utilisateur.getPassword());
    }

    @Override
    public void eliminationProfil(long id_utilisateur){
    utilisateurRepository.deleteCompte(id_utilisateur);

    }

    @Override
    public void modificationMdpOublie(Utilisateur user){
        utilisateurRepository.mdpOublie(user);

    }
    @Override
    public List<Utilisateur> readAll(){
        return utilisateurRepository.viewAllUsers();
    }
    @Override
    public void permanentDeleteUser(long id){
        utilisateurRepository.deleteUserAdminPERMANENT(id);
    }
    @Override
    public List<Utilisateur> voirTousUtilisateurs(){
        return utilisateurRepository.viewAllUsers();

    }
}








