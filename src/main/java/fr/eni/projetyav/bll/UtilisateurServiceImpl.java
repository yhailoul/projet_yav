package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.UtilisateurRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    public UtilisateurServiceImpl(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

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

//    @Override
//    public boolean emailUtilisee(String email){
//        return utilisateurRepository.isEmailUnique(email);
//    }
//
//    @Override
//    public boolean utilisateurExiste(String pseudo) {
//        return utilisateurRepository.isPseudoUnique(pseudo);
//    }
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
//        if(utilisateurRepository.isPseudoUnique(utilisateur.getPseudo())){throw new IllegalArgumentException("ce pseudo existe déjà");}
//        if(utilisateurRepository.isEmailUnique(utilisateur.getEmail())){throw new IllegalArgumentException("cette mail est déjà utilisée");}
           String hashPassword= passwordEncoder.encode(utilisateur.getPassword());
           utilisateur.setPassword(hashPassword);
           this.utilisateurRepository.creerCompte(utilisateur);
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
        String hashPassword= passwordEncoder.encode(user.getPassword());
        user.setPassword(hashPassword);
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
    @Override
    public Utilisateur trouverParPseudo(String pseudo) {
        return utilisateurRepository.findByPseudo(pseudo);


    }
}








