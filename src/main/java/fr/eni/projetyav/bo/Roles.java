package fr.eni.projetyav.bo;

public class Roles {
    private long id;
    private String pseudo;
    private final String administrateur = "ROLE_EMPLOYE";

    public Roles() {
    }

    public Roles(String pseudo) {
        this.pseudo = pseudo;
    }

    public Roles(long id, String pseudo) {
        this.id = id;
        this.pseudo = pseudo;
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

    public String getAdministrateur() {
        return administrateur;
    }

    @Override
    public String toString() {
        return "Roles{" +
                "id=" + id +
                ", pseudo='" + pseudo + '\'' +
                ", administrateur='" + administrateur + '\'' +
                '}';
    }
}
