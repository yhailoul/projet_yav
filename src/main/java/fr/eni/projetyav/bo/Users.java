package fr.eni.projetyav.bo;

public class Users {
    private long id;
    private String pseudo;
    private String motDePasse;
    private boolean actif;

    public Users() {
    }

    public Users(String pseudo, String motDePasse, boolean actif) {
        this.pseudo = pseudo;
        this.motDePasse = motDePasse;
        this.actif = actif;
    }

    public Users(long id, String pseudo, String motDePasse, boolean actif) {
        this.id = id;
        this.pseudo = pseudo;
        this.motDePasse = motDePasse;
        this.actif = actif;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    @Override
    public String toString() {
        return "Users{" +
                "id=" + id +
                ", pseudo='" + pseudo + '\'' +
                ", motDePasse='" + motDePasse + '\'' +
                ", actif=" + actif +
                '}';
    }
}
