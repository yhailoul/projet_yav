package fr.eni.projetyav.bo;

import java.time.LocalDate;

public class AjoutCredit {
    private long idRecompense;
    private LocalDate dateRecompense;
    private long credit;
    private boolean aCliqueAujourdhui; // Pour vérification rapide

    // Constructeurs
    public AjoutCredit() {
        this.dateRecompense = LocalDate.now();
    }

    public AjoutCredit( long pointsGagnes) {
        this();
        this.pointsGagnes = pointsGagnes;
        this.aCliqueAujourdhui = true;
    }
    public AjoutCredit(long idRecompense, long pointsGagnes) {
        this();
        this.idRecompense= idRecompense
        this.pointsGagnes = pointsGagnes;
        this.aCliqueAujourdhui = true;
    }
    public AjoutCredit( long pointsGagnes) {
        this();
        this.pointsGagnes = pointsGagnes;
        this.aCliqueAujourdhui = true;
    }

    // Getters et Setters
    public long getIdRecompense() { return idRecompense; }
    public void setIdRecompense(long idRecompense) { this.idRecompense = idRecompense; }

    public LocalDate getDateRecompense() { return dateRecompense; }
    public void setDateRecompense(LocalDate dateRecompense) { this.dateRecompense = dateRecompense; }

    public long getCredit() { return credit; }
    public void setCredit(long credit) { this.credit = credit; }

    public boolean isaCliqueAujourdhui() { return aCliqueAujourdhui; }
    public void setaCliqueAujourdhui(boolean aCliqueAujourdhui) { this.aCliqueAujourdhui = aCliqueAujourdhui; }

    @java.lang.Override
    public java.lang.String toString() {
        return "AjoutCredit{" +
                "idRecompense=" + idRecompense +
                ", dateRecompense=" + dateRecompense +
                ", credit=" + credit +
                ", aCliqueAujourdhui=" + aCliqueAujourdhui +
                '}';
    }

    // Méthode utilitaire pour vérifier si la récompense est d'aujourd'hui
    public boolean estRecompenseDuJour() {
        return this.dateRecompense.equals(LocalDate.now());
    }

    // Méthode pour vérifier si la récompense est encore valide (moins de 24h)
    public boolean estRecompenseValide() {
        return this.dateRecompense.isEqual(LocalDate.now()) ||
                this.dateRecompense.isAfter(LocalDate.now().minusDays(1));
    }
}