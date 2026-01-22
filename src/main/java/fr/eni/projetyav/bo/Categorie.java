package fr.eni.projetyav.bo;

import java.util.Objects;

public class Categorie {
    private long id_categorie;
    private String libelle;

    public Categorie() {
    }

    public Categorie(String libelle) {
        this.libelle = libelle;
    }

    public Categorie(long id_categorie, String libelle) {
        this.id_categorie = id_categorie;
        this.libelle = libelle;
    }

    public long getId_categorie() {
        return id_categorie;
    }

    public void setId_categorie(long id_categorie) {
        this.id_categorie = id_categorie;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }



    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Categorie categorie)) return false;
        return id_categorie == categorie.id_categorie && Objects.equals(libelle, categorie.libelle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_categorie, libelle);
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Categorie{");
        sb.append("id_categorie=").append(id_categorie);
        sb.append(", libelle='").append(libelle).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
