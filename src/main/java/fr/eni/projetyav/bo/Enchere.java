package fr.eni.projetyav.bo;

import java.time.LocalDate;
import java.util.Objects;

public class Enchere {


    //clef etrangeres
    private long id_article;
    private long id_utilisateur;

    private long id_enchere;
    private LocalDate dateEnchere;
    private long montantEnchere;
    private ArticleVendu articleVendu;
    private Utilisateur utilisateur;

    public Enchere() {
    }

    public Enchere(LocalDate dateEnchere, long montantEnchere, ArticleVendu articleVendu, Utilisateur utilisateur) {
        this.dateEnchere = dateEnchere;
        this.montantEnchere = montantEnchere;
        this.articleVendu = articleVendu;
        this.utilisateur = utilisateur;
    }

    public Enchere(long id_enchere, LocalDate dateEnchere, long montantEnchere, ArticleVendu articleVendu, Utilisateur utilisateur) {
        this.id_enchere = id_enchere;
        this.dateEnchere = dateEnchere;
        this.montantEnchere = montantEnchere;
        this.articleVendu = articleVendu;
        this.utilisateur = utilisateur;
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

    public long getMontantEnchere() {
        return montantEnchere;
    }

    public void setMontantEnchere(long montantEnchere) {
        this.montantEnchere = montantEnchere;
    }

    public ArticleVendu getArticleVendu() {
        return articleVendu;
    }

    public void setArticleVendu(ArticleVendu articleVendu) {
        this.articleVendu = articleVendu;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }
    public long getId_article() {
        return id_article;
    }

    public void setId_article(long id_article) {
        this.id_article = id_article;
    }

    public long getId_utilisateur() {
        return id_utilisateur;
    }

    public void setId_utilisateur(long id_utilisateur) {
        this.id_utilisateur = id_utilisateur;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Enchere enchere)) return false;
        return id_enchere == enchere.id_enchere && montantEnchere == enchere.montantEnchere && Objects.equals(dateEnchere, enchere.dateEnchere) && Objects.equals(articleVendu, enchere.articleVendu) && Objects.equals(utilisateur, enchere.utilisateur);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_enchere, dateEnchere, montantEnchere, articleVendu, utilisateur);
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Enchere{");
        sb.append("id_enchere=").append(id_enchere);
        sb.append(", dateEnchere=").append(dateEnchere);
        sb.append(", montantEnchere=").append(montantEnchere);
        sb.append(", articleVendu=").append(articleVendu);
        sb.append(", utilisateur=").append(utilisateur);
        sb.append('}');
        return sb.toString();
    }
}