package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.AjoutCredit;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


@Repository
public class AjoutCreditRepositorySql implements AjoutCreditRepository{

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public AjoutCreditRepositorySql(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    @Transactional
    public void enregistrerRecompense(AjoutCredit recompense) {

        String sqlUtilisateur= "UPDATE utilisateur SET credit = credit + :credit WHERE id_utilisateur = :id_utilisateur";
        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("id_utilisateur",recompense.getUtilisateurId());
        map.addValue("credit",recompense.getCredit());
        namedParameterJdbcTemplate.update(sqlUtilisateur,map);



        String sql = "INSERT INTO recompenses_quotidiennes (utilisateur_id, date_recompense, credit) " +
                "VALUES (:utilisateurId, :dateRecompense, :credit)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("utilisateurId", recompense.getUtilisateurId())
                .addValue("dateRecompense", recompense.getDateRecompense())
                .addValue("credit", recompense.getCredit());
        KeyHolder keyHolder = new GeneratedKeyHolder();
        namedParameterJdbcTemplate.update(sql, params, keyHolder);

        if (keyHolder.getKey() != null) {
            recompense.setIdRecompense(keyHolder.getKey().longValue());
        }
    }

    @Override
    public boolean aDejaRecompenseAujourdhui(long utilisateurId) {
        String sql = "SELECT COUNT(*) FROM recompenses_quotidiennes " +
                "WHERE utilisateur_id = :utilisateurId AND date_recompense = :aujourdhui";

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("utilisateurId", utilisateurId)
                .addValue("aujourdhui", LocalDate.now());

        Integer count = namedParameterJdbcTemplate.queryForObject(sql, params, Integer.class);
        return count != null && count > 0;
    }
}