package fr.eni.projetyav.bo;

import java.time.LocalDate;

public class AjoutCredit {
    private long idRecompense;
    private long utilisateurId;
    private LocalDate dateRecompense;
    private long credit;
    private boolean aCliqueAujourdhui; // Pour vérification rapide

    public AjoutCredit() {
    }

    public AjoutCredit(long idRecompense, long utilisateurId, LocalDate dateRecompense, long credit, boolean aCliqueAujourdhui) {
        this.idRecompense = idRecompense;
        this.utilisateurId = utilisateurId;
        this.dateRecompense = dateRecompense;
        this.credit = credit;
        this.aCliqueAujourdhui = aCliqueAujourdhui;
    }

    public AjoutCredit(long utilisateurId, LocalDate dateRecompense, long credit, boolean aCliqueAujourdhui) {
        this.utilisateurId = utilisateurId;
        this.dateRecompense = dateRecompense;
        this.credit = credit;
        this.aCliqueAujourdhui = aCliqueAujourdhui;
    }

    public long getIdRecompense() {
        return idRecompense;
    }

    public void setIdRecompense(long idRecompense) {
        this.idRecompense = idRecompense;
    }

    public long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public LocalDate getDateRecompense() {
        return dateRecompense;
    }

    public void setDateRecompense(LocalDate dateRecompense) {
        this.dateRecompense = dateRecompense;
    }

    public long getCredit() {
        return credit;
    }

    public void setCredit(long credit) {
        this.credit = credit;
    }

    public boolean isaCliqueAujourdhui() {
        return aCliqueAujourdhui;
    }

    public void setaCliqueAujourdhui(boolean aCliqueAujourdhui) {
        this.aCliqueAujourdhui = aCliqueAujourdhui;
    }

    @Override
    public String toString() {
        return "AjoutCredit{" +
                "idRecompense=" + idRecompense +
                ", utilisateurId=" + utilisateurId +
                ", dateRecompense=" + dateRecompense +
                ", credit=" + credit +
                ", aCliqueAujourdhui=" + aCliqueAujourdhui +
                '}';
    }
}