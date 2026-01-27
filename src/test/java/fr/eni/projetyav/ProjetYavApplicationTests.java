package fr.eni.projetyav;

import fr.eni.projetyav.bll.UtilisateurService;
import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.UtilisateurRepository;
import fr.eni.projetyav.dto.ModificationProfilDTO;
import org.junit.jupiter.api.Assertions;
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
        utilisateurService.utilisateurExiste("pseudo123","yasmine!192");
    }

   @Test
    void testModificationProfil(){
        long id_utilisateur =3;
        // je dois d'aboud avoir un utilisateur à modifier
        Utilisateur user = new Utilisateur();
        user.setId_utilisateur(id_utilisateur);
        user.setPseudo("NotTheOldUser");
        user.setNom("diMarco");
        user.setPrenom("Giulio");
        user.setEmail("gianlucaaaaaa@hotmail.com");
        user.setTelephone(1235456789);
        user.setMotDePasse("Pa$$w0rd");
        user.setRue("25, avenue IX novembre");
        user.setCodePostal(35650);
        user.setVille("Le Rheu");
        user.setCredit(5000000);
        user.setActif(true);
        user.setAdministrateur(false);

        utilisateurService.insertionProfilDansBDD(user);

        ModificationProfilDTO modif = new ModificationProfilDTO();
        //test modification pseudo, nom et prénom
        modif.setPseudo("newPseudo987");
        modif.setNom("Villetta");
        modif.setPrenom("Gennaro");

        utilisateurService.modificationProfil(id_utilisateur, modif);

        Utilisateur updatedUser = utilisateurService.getUserById(3);

       Assertions.assertNotNull(updatedUser, "L'utilisateur mis à jour ne doit pas être null");
       Assertions.assertEquals(modif.getPseudo(), updatedUser.getPseudo(), "Le pseudo n'a pas été mis à jour");
       Assertions.assertEquals(modif.getNom(), updatedUser.getNom(), "Le nom n'a pas été mis à jour");
       Assertions.assertEquals(modif.getPrenom(), updatedUser.getPrenom(), "Le prénom n'a pas été mis à jour");

    }
    @Test
    public void testEliminationProfil () {
        long id_utilisateur =3;
        // je dois d'aboud avoir un utilisateur à modifier
        Utilisateur user = new Utilisateur();
        user.setId_utilisateur(id_utilisateur);
        user.setPseudo("oldUser134");
        user.setNom("Capoferri");
        user.setPrenom("Erica");
        user.setEmail("eri@capof.it");
        user.setTelephone(119304647);
        user.setMotDePasse("password");
        user.setRue("27, rue XX septembre");
        user.setCodePostal(44000);
        user.setVille("Nantes");
        user.setCredit(0);
        user.setActif(true);
        user.setAdministrateur(false);

        utilisateurService.insertionProfilDansBDD(user);
        utilisateurService.eliminationProfil(user.getId_utilisateur());

    }

    @Test
    public void mdpOublieChangement(){
        long id_utilisateur =4;

        Utilisateur user = new Utilisateur();
        user.setId_utilisateur(id_utilisateur);
        user.setPseudo("NewUserHaha12345");
        user.setNom("DeSantis");
        user.setPrenom("Maria");
        user.setEmail("mari@desantis.fr");
        user.setTelephone(123456000);
        user.setMotDePasse("MariatheBest123");
        user.setRue("17, route du IV OCTOBRE");
        user.setCodePostal(23154);
        user.setVille("FRANCE");
        user.setCredit(0);
        user.setActif(true);
        user.setAdministrateur(false);

        utilisateurService.insertionProfilDansBDD(user);
        utilisateurService.modificationMdpOublie(user);
    }

}