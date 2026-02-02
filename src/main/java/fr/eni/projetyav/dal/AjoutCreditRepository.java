package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.AjoutCredit;

import java.time.LocalDate;
import java.util.List;

public interface AjoutCreditRepository {
    void enregistrerRecompense(AjoutCredit recompense);

    boolean aDejaRecompenseAujourdhui(long utilisateurId);

}
