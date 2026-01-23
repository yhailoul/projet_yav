package fr.eni.projetyav;

import fr.eni.projetyav.bll.UtilisateurService;
import fr.eni.projetyav.bo.Utilisateur;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProjetYavApplicationTests {

    @Autowired
    UtilisateurService utilisateurService;

    @Test
    void contextLoads() {
    }

    @Test
    void testCreateUser () {
        Utilisateur user = new Utilisateur("pseudo123","nom","prenom","email@email.fr",0707070707,"123, rue mdr",35000,"rennes","mdpMDPM1D2P3",0,false,false);
        utilisateurService.CanInsertUserIntoDb(user);
    }
}