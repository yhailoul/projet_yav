package fr.eni.projetyav.bo;

import java.util.Objects;

public class Retrait {
    private long id_retrait;
    private String rue;
    private long codePostal;
    private String ville;
    private ArticleVendu articleVendu;

    public Retrait() {
    }

    public Retrait(String rue, long codePostal, String ville, ArticleVendu articleVendu) {
        this.rue = rue;
        this.codePostal = codePostal;
        this.ville = ville;
        this.articleVendu = articleVendu;
    }

    public Retrait(long id_retrait, String rue, long codePostal, String ville, ArticleVendu articleVendu) {
        this.id_retrait = id_retrait;
        this.rue = rue;
        this.codePostal = codePostal;
        this.ville = ville;
        this.articleVendu = articleVendu;
    }

    public long getId_retrait() {
        return id_retrait;
    }

    public void setId_retrait(long id_retrait) {
        this.id_retrait = id_retrait;
    }

    public String getRue() {
        return rue;
    }

    public void setRue(String rue) {
        this.rue = rue;
    }

    public long getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(long codePostal) {
        this.codePostal = codePostal;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public ArticleVendu getArticleVendu() {
        return articleVendu;
    }

    public void setArticleVendu(ArticleVendu articleVendu) {
        this.articleVendu = articleVendu;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Retrait retrait)) return false;
        return id_retrait == retrait.id_retrait && codePostal == retrait.codePostal && Objects.equals(rue, retrait.rue) && Objects.equals(ville, retrait.ville) && Objects.equals(articleVendu, retrait.articleVendu);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_retrait, rue, codePostal, ville, articleVendu);
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Retrait{");
        sb.append("id_retrait=").append(id_retrait);
        sb.append(", rue='").append(rue).append('\'');
        sb.append(", codePostal=").append(codePostal);
        sb.append(", ville='").append(ville).append('\'');
        sb.append(", articleVendu=").append(articleVendu);
        sb.append('}');
        return sb.toString();
    }
}
