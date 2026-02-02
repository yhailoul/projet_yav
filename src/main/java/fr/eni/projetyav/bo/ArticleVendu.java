package fr.eni.projetyav.bo;

import java.time.LocalDate;
import java.util.Objects;

public class ArticleVendu {


    //clef étrangères
    private long id_utilisateur;
    private long id_categorie;

    private long id_article;
    private String nomArticle;
    private String description;
    private LocalDate dateDebutEnchere;
    private LocalDate dateFinEnchere;
    private long miseAPrix;
    //je mets un wrapper pour qu'il puisse etre nullable
    private Long prixVente;
    private Boolean etatVente;

    private Utilisateur utilisateur;
    private Categorie categorie;

    public ArticleVendu(long id_utilisateur, long id_categorie, long id_article, String nomArticle, String description, LocalDate dateDebutEnchere, LocalDate dateFinEnchere, long miseAPrix, Long prixVente, Boolean etatVente, Utilisateur utilisateur, Categorie categorie) {
        this.id_utilisateur = id_utilisateur;
        this.id_categorie = id_categorie;
        this.id_article = id_article;
        this.nomArticle = nomArticle;
        this.description = description;
        this.dateDebutEnchere = dateDebutEnchere;
        this.dateFinEnchere = dateFinEnchere;
        this.miseAPrix = miseAPrix;
        this.prixVente = prixVente;
        this.etatVente = etatVente;
        this.utilisateur = utilisateur;
        this.categorie = categorie;
    }



    public ArticleVendu() {
    }

    //constructeur pour l'ajout
    public ArticleVendu(String nomArticle, String description, LocalDate dateDebutEnchere, LocalDate dateFinEnchere, long miseAPrix, Categorie categorie) {
        this.nomArticle = nomArticle;
        this.description = description;
        this.dateDebutEnchere = dateDebutEnchere;
        this.dateFinEnchere = dateFinEnchere;
        this.miseAPrix = miseAPrix;
        this.categorie = categorie;
    }

    public ArticleVendu(String nomArticle, String description, LocalDate dateDebutEnchere, LocalDate dateFinEnchere, long miseAPrix, Long prixVente, Utilisateur utilisateur, Boolean etatVente, Categorie categorie) {
        this.nomArticle = nomArticle;
        this.description = description;
        this.dateDebutEnchere = dateDebutEnchere;
        this.dateFinEnchere = dateFinEnchere;
        this.miseAPrix = miseAPrix;
        this.prixVente = prixVente;
        this.utilisateur = utilisateur;
        this.etatVente = etatVente;
        this.categorie = categorie;
    }

    public ArticleVendu(long id_article, String nomArticle, String description, LocalDate dateDebutEnchere, LocalDate dateFinEnchere, long miseAPrix, Long prixVente, Boolean etatVente, Utilisateur utilisateur, Categorie categorie) {
        this.id_article = id_article;
        this.nomArticle = nomArticle;
        this.description = description;
        this.dateDebutEnchere = dateDebutEnchere;
        this.dateFinEnchere = dateFinEnchere;
        this.miseAPrix = miseAPrix;
        this.prixVente = prixVente;
        this.etatVente = etatVente;
        this.utilisateur = utilisateur;
        this.categorie = categorie;
    }

    public long getId_utilisateur() {
        return id_utilisateur;
    }

    public void setId_utilisateur(long id_utilisateur) {
        this.id_utilisateur = id_utilisateur;
    }

    public long getId_categorie() {
        return id_categorie;
    }

    public void setId_categorie(long id_categorie) {
        this.id_categorie = id_categorie;
    }
    public String getNomArticle() {
        return nomArticle;
    }

    public void setNomArticle(String nomArticle) {
        this.nomArticle = nomArticle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDateDebutEnchere() {
        return dateDebutEnchere;
    }

    public void setDateDebutEnchere(LocalDate dateDebutEnchere) {
        this.dateDebutEnchere = dateDebutEnchere;
    }

    public LocalDate getDateFinEnchere() {
        return dateFinEnchere;
    }

    public void setDateFinEnchere(LocalDate dateFinEnchere) {
        this.dateFinEnchere = dateFinEnchere;
    }

    public long getId_article() {
        return id_article;
    }

    public void setId_article(long id_article) {
        this.id_article = id_article;
    }

    public long getMiseAPrix() {
        return miseAPrix;
    }

    public void setMiseAPrix(long miseAPrix) {
        this.miseAPrix = miseAPrix;
    }

    public Boolean isEtatVente() {
        return etatVente;
    }

    public void setEtatVente(Boolean etatVente) {
        this.etatVente = etatVente;
    }

    public Long getPrixVente() {
        return prixVente;
    }

    public void setPrixVente(Long prixVente) {
        this.prixVente = prixVente;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ArticleVendu that)) return false;
        return id_article == that.id_article && miseAPrix == that.miseAPrix && prixVente == that.prixVente && etatVente == that.etatVente && Objects.equals(nomArticle, that.nomArticle) && Objects.equals(description, that.description) && Objects.equals(dateDebutEnchere, that.dateDebutEnchere) && Objects.equals(dateFinEnchere, that.dateFinEnchere) && Objects.equals(utilisateur, that.utilisateur) && Objects.equals(categorie, that.categorie);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_article, nomArticle, description, dateDebutEnchere, dateFinEnchere, miseAPrix, prixVente, etatVente, utilisateur, categorie);
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("ArticleVendu{");
        sb.append("id_article=").append(id_article);
        sb.append(", nomArticle='").append(nomArticle).append('\'');
        sb.append(", description='").append(description).append('\'');
        sb.append(", dateDebutEnchere=").append(dateDebutEnchere);
        sb.append(", dateFinEnchere=").append(dateFinEnchere);
        sb.append(", miseAPrix=").append(miseAPrix);
        sb.append(", prixVente=").append(prixVente);
        sb.append(", etatVente=").append(etatVente);
        sb.append(", utilisateur=").append(utilisateur);
        sb.append(", categorie=").append(categorie);
        sb.append('}');
        return sb.toString();
    }
}
