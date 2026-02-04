package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.AjoutCreditRepository;
import fr.eni.projetyav.dal.UtilisateurRepository;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import fr.eni.projetyav.bo.AjoutCredit;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class AjoutCreditServiceImpl implements AjoutCreditService {

    AjoutCreditRepository ajoutCreditRepository;
    UtilisateurRepository utilisateurRepository;
    private final Random random = new Random();

    // Configuration des récompenses

    private static final int POINTS_MAX = 50;
    private static final int BONUS_CONSECUTIF = 5; // Bonus par jour consécutif

    public AjoutCreditServiceImpl(AjoutCreditRepository ajoutCreditRepository, UtilisateurRepository utilisateurRepository) {
        this.ajoutCreditRepository = ajoutCreditRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    @Transactional
    public Map<String, Object> cliquerPourRecompense(Utilisateur utilisateur) {
        Map<String, Object> result = new HashMap<>();

        // Vérifier si l'utilisateur a déjà cliqué aujourd'hui
        if (ajoutCreditRepository.aDejaRecompenseAujourdhui(utilisateur.getId_utilisateur())) {
            result.put("success", false);
            result.put("message", "Vous avez déjà réclamé votre récompense quotidienne aujourd'hui !");
            result.put("peutCliquer", false);
            return result;
        }

        // Calculer les points à attribuer
        long pointsBase = (utilisateur.getCredit());
        int bonusConsecutif =POINTS_MAX;
        long  pointsTotaux = pointsBase + bonusConsecutif;

        // Créer et enregistrer la récompense
        AjoutCredit recompense = new AjoutCredit(utilisateur.getId_utilisateur(), LocalDate.now(), pointsTotaux, true);



        ajoutCreditRepository.enregistrerRecompense(recompense);

        // Mettre à jour les crédits de l'utilisateur
        utilisateur.setCredit(pointsTotaux);
        utilisateurRepository.miseAJourDuCompte(utilisateur);

        // Préparer la réponse
        result.put("success", true);
        result.put("message", "Récompense quotidienne réclamée avec succès !");
        result.put("pointsGagnes", pointsTotaux);
        result.put("pointsBase", pointsBase);
        result.put("bonusConsecutif", bonusConsecutif);
        result.put("nouveauxCredits", utilisateur.getCredit());
        result.put("peutCliquer", false);
        result.put("prochainClique", LocalDate.now().plusDays(1).atStartOfDay());
        return result;
    }

    @Override
    public boolean peutCliquerAujourdhui(long utilisateurId) {
        return !ajoutCreditRepository.aDejaRecompenseAujourdhui(utilisateurId);
    }


}