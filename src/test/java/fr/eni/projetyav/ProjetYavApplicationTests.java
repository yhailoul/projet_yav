package fr.eni.projetyav;

import fr.eni.projetyav.bll.UtilisateurService;
import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.UtilisateurRepository;
import fr.eni.projetyav.dto.ModificationProfilDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProjetYavApplicationTests {

    @Autowired
    UtilisateurService utilisateurService;

    @Autowired
    UtilisateurRepository utilisateurRepository;

    @Test
    void contextLoads() {
    }

    @Test
    void testCreateUser () {
        Utilisateur user = new Utilisateur("pseudo123","nom","prenom","email@email.fr",0707070707,"123, rue mdr",35000,"rennes","mdpMDPM1D2P3",0,false,false);
        utilisateurService.insertionProfilDansBDD(user);
    }
    @Test
    void testExistedDansDB(){
        //enfaite il cherche dans la base de données, si il trouve ce que je cherche alors le test passe,
        // s'il n'y a pas ce que j'ai saisi en tant que mdp et user le test ne passe pas
        utilisateurService.getUserById(1);
    }

   @Test
    void testModificationProfil(){
        long id_utilisateur =3;
        // je dois d'aboud avoir un utilisateur à modifier
        Utilisateur user = new Utilisateur();
        //user.setId_utilisateur(id_utilisateur);
        user.setPseudo("oldUser134");
        user.setNom("Capoferri");
        user.setPrenom("Erica");
        user.setEmail("eri@capof.it");
        user.setTelephone(119304647);
        user.setRue("27, rue XX septembre");
        user.setCodePostal(44000);
        user.setVille("Nantes");

        ModificationProfilDTO modif = new ModificationProfilDTO();
        //test modification pseudo, nom et prénom
        modif.setPseudo("newPseudo987");
        modif.setNom("Villetta");
        modif.setPrenom("Gennaro");
        utilisateurService.modificationProfil(1, modif);

        if ( (modif.getPseudo().equals(user.getPseudo())) && (modif.getNom().equals(user.getNom())) && modif.getPrenom().equals(user.getPrenom())){
            System.out.println("les attributs n'ont pas été changé !");
        } else {
            System.out.println("changement réussi !! ");
        }

    }

    @Test
    void TestModificationPassword(){
        Utilisateur user = new Utilisateur("pseudo123","nom","prenom","email@email.fr",0707070707,"123, rue mdr",35000,"rennes","mdpMDPM1D2P3",0,false,false);
        utilisateurService.modificationMdpOublie(user);
    }
    @Test
    void TestEliminationCompteUser (){
        long id_utilisateur=1;
        utilisateurService.eliminationProfil(id_utilisateur);
    }

}