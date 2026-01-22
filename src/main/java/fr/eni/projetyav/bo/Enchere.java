package fr.eni.projetyav.bo;

import java.time.LocalDate;
import java.util.Objects;

public class Enchere {
    private long id_enchere ;
    private LocalDate dateEnchere;
    private long montantEnchere;

    public Enchere() {
    }

    public Enchere(LocalDate dateEnchere, long montantEnchere) {
        this.dateEnchere = dateEnchere;
        this.montantEnchere = montantEnchere;
    }

    public Enchere(long id_enchere, LocalDate dateEnchere, long montantEnchere) {
        this.id_enchere = id_enchere;
        this.dateEnchere = dateEnchere;
        this.montantEnchere = montantEnchere;
    }

    public long getMontantEnchere() {
        return montantEnchere;
    }

    public void setMontantEnchere(long montantEnchere) {
        this.montantEnchere = montantEnchere;
    }

    public long getId_enchere() {
        return id_enchere;
    }

    public void setId_enchere(long id_enchere) {
        this.id_enchere = id_enchere;
    }

    public LocalDate getDateEnchere() {
        return dateEnchere;
    }

    public void setDateEnchere(LocalDate dateEnchere) {
        this.dateEnchere = dateEnchere;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Enchere enchere)) return false;
        return id_enchere == enchere.id_enchere && montantEnchere == enchere.montantEnchere && Objects.equals(dateEnchere, enchere.dateEnchere);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_enchere, dateEnchere, montantEnchere);
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Enchere{");
        sb.append("id_enchere=").append(id_enchere);
        sb.append(", dateEnchere=").append(dateEnchere);
        sb.append(", montantEnchere=").append(montantEnchere);
        sb.append('}');
        return sb.toString();
    }
}
