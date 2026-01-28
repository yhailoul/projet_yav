package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.UtilisateurRepository;
import fr.eni.projetyav.dto.ModificationProfilDTO;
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
    public Utilisateur utilisateurExiste(String pseudo, String mot_de_passe) {
        Utilisateur user = this.utilisateurRepository.seConnecter(pseudo, mot_de_passe);
        if (user != null && user.getMotDePasse().equals(mot_de_passe)) {
            return user;
        }
        return null;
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
    public Utilisateur modificationProfil(long id_utilisateur, ModificationProfilDTO profilDTO){
        //je récupère l'utilisateur que je veux modifier depuis la BDD
        Utilisateur utilisateur = utilisateurRepository.findById(id_utilisateur);
        //si l'utilisateur n'existe pas alors on ne pourra pas faire de modif
        if (utilisateur == null) {
            throw new IllegalArgumentException("Utilisateur non trouvé");
        }
        //je ne modifie que dans les champs fournis
        /*en gros je vérifie que ce que je dois modifier contient déja quelquechose,
        je ne peux pas modifier quelquechose qui n'existe pas ou qui a valeu null
        */
        //pseudo
        if (profilDTO.getPseudo() != null && !profilDTO.getPseudo().trim().isEmpty())
            utilisateur.setPseudo(profilDTO.getPseudo().trim());
        //nom
        if (profilDTO.getNom() != null && !profilDTO.getNom().trim().isEmpty())
            utilisateur.setNom(profilDTO.getNom().trim());
        //prenom
        if (profilDTO.getPrenom() != null && !profilDTO.getPrenom().trim().isEmpty())
            utilisateur.setPrenom(profilDTO.getNom().trim());
        //email
        if (profilDTO.getEmail() != null && !profilDTO.getEmail().trim().isEmpty())
            utilisateur.setEmail(profilDTO.getEmail().trim());
        //telephone
        if (profilDTO.getTelephone() != null && !profilDTO.getTelephone().trim().isEmpty())
            utilisateur.setTelephone(Long.parseLong(profilDTO.getTelephone().trim()));
        //rue
        if (profilDTO.getRue() != null && !profilDTO.getRue().trim().isEmpty())
            utilisateur.setRue(profilDTO.getRue().trim());
        //code postal
        if (profilDTO.getCodePostal() != null && !profilDTO.getCodePostal().trim().isEmpty())
            utilisateur.setCodePostal(Long.parseLong(profilDTO.getCodePostal().trim()));
        //ville
        if (profilDTO.getVille() != null && !profilDTO.getVille().trim().isEmpty())
            utilisateur.setVille(profilDTO.getVille().trim());
        if (profilDTO.getMotDePasse() != null && !profilDTO.getMotDePasse().trim().isEmpty())
            utilisateur.setMotDePasse(profilDTO.getMotDePasse().trim());
        utilisateurRepository.creerCompte(utilisateur);
        return utilisateur;
    }

    @Override
    public boolean verifierMotDePasse(String pseudo, String mdp) {
        Utilisateur utilisateur = utilisateurRepository.findByPseudo(pseudo);
        if (utilisateur == null) {
            return false;
        }
        return passwordEncoder.matches(mdp, utilisateur.getMotDePasse());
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
    public void permanentDeleteUser(long id){
        utilisateurRepository.deleteUserAdminPERMANENT(id);
    }
    @Override
    public List<Utilisateur> voirTousUtilisateurs(){
        return utilisateurRepository.viewAllUsers();

    }
}








