package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.AjoutCredit;
import fr.eni.projetyav.bo.Utilisateur;

import java.util.Map;

public interface AjoutCreditService {

    // Cliquer pour obtenir la récompense quotidienne
    Map<String, Object> cliquerPourRecompense(Utilisateur utilisateur);

    // Vérifier si l'utilisateur peut cliquer aujourd'hui
    boolean peutCliquerAujourdhui(long utilisateurId);

}