package fr.eni.projetyav.bo;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

//beans nécessaires pour se conformer à la BDD
public class Utilisateur extends ArticleVendu {
//    private long id_utilisateur;
//    @NotNull(message="il faut remplir ce champs")
//    @Size(min=3, max=255, message = "la taille doit être entre 3 et 255 caractères alphanumériques")
//    private String pseudo;
//    @NotNull (message="il faut remplir ce champs")
//    @Size(min=3, max=255, message = "la taille doit être entre 3 et 255 caractères.")
//    private String nom;
//    @NotNull (message="il faut remplir ce champs")
//    @Size(min=3, max=255, message = "la taille doit être entre 3 et 255 caractères.")
//    private String prenom;
//    @NotNull(message="il faut remplir ce champs")
//    @Email
//    private String email;
//    @NotNull (message="il faut remplir ce champs")
//    @Size(min = 10, max = 10,  message="il faut 10 chiffres")
//    private long telephone;
//    @NotNull (message="il faut remplir ce champs")
//    @Size(min = 10, max = 255)
//    private String rue;
//    @NotNull (message="il faut remplir ce champs")
//    @Size(min = 5, max = 5)
//    private long codePostal;
//    @NotNull (message="il faut remplir ce champs")
//    @Size(min = 3, max = 255)
//    private String ville;
//    //par souci de simplicité, on utilisera String plutôt que char même si c'est moins sécurisé
//    @NotNull (message="il faut remplir ce champs")
//    @Size(min = 8, max = 255, message = "il faut minimum 8 caractères pour le mot de passe")
//    private String password;
//    @NotNull
//    private long credit = 0;
//    private String administrateur = "ROLE_USER";
//    private boolean actif = true;

    private long id_utilisateur;
    private String pseudo;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String rue;
    private long codePostal;
    private String ville;
    private String password;
    private long credit = 500;
    private String administrateur = "ROLE_USER";
    private boolean actif = true;

    public Utilisateur() {
    }

    public Utilisateur(long id_utilisateur, String pseudo, String nom, String prenom, String email, String telephone, String rue, long codePostal, String ville, String password, long credit, String administrateur, boolean actif) {
        this.id_utilisateur = id_utilisateur;
        this.pseudo = pseudo;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.rue = rue;
        this.codePostal = codePostal;
        this.ville = ville;
        this.password = password;
        this.credit = credit;
        this.administrateur = administrateur;
        this.actif = actif;
    }

    public Utilisateur(String pseudo, String nom, String prenom, String email, String telephone, String rue, long codePostal, String ville, String password, long credit, String administrateur, boolean actif) {
        this.pseudo = pseudo;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.rue = rue;
        this.codePostal = codePostal;
        this.ville = ville;
        this.password = password;
        this.credit = credit;
        this.administrateur = administrateur;
        this.actif = actif;
    }

    public long getId_utilisateur() {
        return id_utilisateur;
    }

    public void setId_utilisateur(long id_utilisateur) {
        this.id_utilisateur = id_utilisateur;
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public long getCredit() {
        return credit;
    }

    public void setCredit(long credit) {
        this.credit = credit;
    }

    public String getAdministrateur() {
        return administrateur;
    }

    public void setAdministrateur(String administrateur) {
        this.administrateur = administrateur;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "id_utilisateur=" + id_utilisateur +
                ", pseudo='" + pseudo + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", telephone=" + telephone +
                ", rue='" + rue + '\'' +
                ", codePostal=" + codePostal +
                ", ville='" + ville + '\'' +
                ", password='" + password + '\'' +
                ", credit=" + credit +
                ", administrateur='" + administrateur + '\'' +
                ", actif=" + actif +
                '}';
    }
}
