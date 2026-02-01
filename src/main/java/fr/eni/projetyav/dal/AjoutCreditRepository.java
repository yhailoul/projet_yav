package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.AjoutCredit;

import java.time.LocalDate;
import java.util.List;

public interface RecompenseQuotidienneRepository {

    // Enregistrer une récompense
    void enregistrerRecompense(AjoutCrédit recompense);

    // Vérifier si l'utilisateur a déjà eu sa récompense aujourd'hui
    boolean aDejaRecompenseAujourdhui(long utilisateurId);

    // Obtenir la récompense d'aujourd'hui pour un utilisateur
    RecompenseQuotidienne getRecompenseDuJour(long utilisateurId);

    // Obtenir l'historique des récompenses d'un utilisateur
    List<AjoutCredit> getHistoriqueRecompenses(long utilisateurId);

    // Obtenir le nombre total de points gagnés via les récompenses
    long getTotalPointsGagnes(long utilisateurId);

    // Obtenir le nombre de jours consécutifs de récompenses
    int getJoursConsecutifs(long utilisateurId);

    // Obtenir la dernière date de récompense
    LocalDate getDerniereDateRecompense(long utilisateurId);
}