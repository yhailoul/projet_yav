package fr.eni.projetyav.bo;

import java.time.LocalDate;

public class AjoutCredit {
    private long idRecompense;
    private LocalDate dateRecompense;
    private long credit;
    private boolean aCliqueAujourdhui; // Pour vérification rapide

    public AjoutCredit() {
    }

    public AjoutCredit(LocalDate dateRecompense, long credit, boolean aCliqueAujourdhui) {
        this.dateRecompense = dateRecompense;
        this.credit = credit;
        this.aCliqueAujourdhui = aCliqueAujourdhui;
    }

    public AjoutCredit(long idRecompense, LocalDate dateRecompense, long credit, boolean aCliqueAujourdhui) {
        this.idRecompense = idRecompense;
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
                ", dateRecompense=" + dateRecompense +
                ", credit=" + credit +
                ", aCliqueAujourdhui=" + aCliqueAujourdhui +
                '}';
    }
}