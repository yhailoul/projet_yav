package fr.eni.projetyav.bll;

import fr.eni.projetyav.bo.Enchere;
import fr.eni.projetyav.bo.Utilisateur;
import fr.eni.projetyav.dal.EnchereRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnchereManagerImpl implements EnchereManager {

    EnchereRepository enchereRepository;

    public EnchereManagerImpl(EnchereRepository enchereRepository) {this.enchereRepository = enchereRepository;}

    @Override
    public List<Enchere> voirToutesLesEncheres() {
        return this.enchereRepository.voirToutesLesEncheres();
    }

    public List<Enchere> listeEncheresEnCours(String nomArticle, Long id_categorie) {
        LocalDate today = LocalDate.now();
        List<Enchere> encheresFiltrees = enchereRepository.voirToutesLesEncheres()



                .stream()

                //enchere en cours
                .filter(e -> e.getArticleVendu() != null
                        && e.getArticleVendu().getDateFinEnchere() != null
                && e.getArticleVendu().getDateFinEnchere().isAfter(today)
                )

                //filtre sur le nom de l'article
                .filter(e -> nomArticle == null || nomArticle.isBlank()
                || e.getArticleVendu().getNomArticle()
                                .toLowerCase()
                                .contains(nomArticle.toLowerCase())
                )

                //filtre sur catégorie
                .filter(e -> id_categorie == null
                || (e.getArticleVendu().getCategorie() != null
                        && e.getArticleVendu().getCategorie().getId_categorie() == (id_categorie)))

                .collect(Collectors.toList());
        System.out.println("listeEncheresEnCours");
        return encheresFiltrees;
    }

    @Override
    public void proposerEnchere(long id_enchere, Utilisateur utilisateur, long montantEnchere)
    {this.enchereRepository.proposerEnchere(id_enchere, utilisateur,montantEnchere);}

    @Override
    public Enchere trouverEnchereParId(long id) {
        return this.enchereRepository.trouverEnchereParId(id);
    }

    @Override
    public void modifEnchere(Enchere enchere) {
        this.enchereRepository.modifEnchere(enchere);
    }

    @Override
    public void supprimerEnchere(long id) {
        this.enchereRepository.supprimerEnchere(id);
    }

    @Override
    public List<Enchere> listeEncheresEnCours() {this.enchereRepository.listeEncheresEnCours();
        return List.of();
    }

    }
