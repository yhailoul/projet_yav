package fr.eni.projetyav.dal;

import fr.eni.projetyav.bo.AjoutCredit;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class AjoutCreditRepositorySql implements AjoutCreditRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public AjoutCreditRepositorySql(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public void enregistrerRecompense(AjoutCredit recompense) {
        String sql = "INSERT INTO recompenses_quotidiennes (utilisateur_id, date_recompense, credit) " +
                "VALUES (:utilisateurId, :dateRecompense, :credit)";
        String sqlUtilisateur= "INSERT INTO utilisateurs (credit) values (:credit) where id_utilisateur=:id_idUtilisateur";
        //peut être j'ai même pas besoin je dit juste que utilisateur id est une foreign key qui référence utilisateur (id_utilisateur);

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("utilisateurId", recompense.getUtilisateurId())
                .addValue("dateRecompense", recompense.getDateRecompense())
                .addValue("credit", recompense.getCredit());
        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("id",id_utilisateur);
        map.addValue("credit",credit);
        namedParameterJdbcTemplate.update(sqlUtilisateur,map);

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

    @Override
    public RecompenseQuotidienne getRecompenseDuJour(long utilisateurId) {
        String sql = "SELECT * FROM recompenses_quotidiennes " +
                "WHERE utilisateur_id = :utilisateurId AND date_recompense = :aujourdhui " +
                "LIMIT 1";

        try {
            return namedParameterJdbcTemplate.queryForObject(
                    sql,
                    new MapSqlParameterSource()
                            .addValue("utilisateurId", utilisateurId)
                            .addValue("aujourdhui", LocalDate.now()),
                    new BeanPropertyRowMapper<>(RecompenseQuotidienne.class)
            );
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<RecompenseQuotidienne> getHistoriqueRecompenses(long utilisateurId) {
        String sql = "SELECT * FROM recompenses_quotidiennes " +
                "WHERE utilisateur_id = :utilisateurId " +
                "ORDER BY date_recompense DESC " +
                "LIMIT 30"; // Limiter aux 30 derniers jours

        return namedParameterJdbcTemplate.query(
                sql,
                new MapSqlParameterSource("utilisateurId", utilisateurId),
                new BeanPropertyRowMapper<>(RecompenseQuotidienne.class)
        );
    }

    @Override
    public long getTotalPointsGagnes(long utilisateurId) {
        String sql = "SELECT COALESCE(SUM(points_gagnes), 0) FROM recompenses_quotidiennes " +
                "WHERE utilisateur_id = :utilisateurId";

        Long total = namedParameterJdbcTemplate.queryForObject(
                sql,
                new MapSqlParameterSource("utilisateurId", utilisateurId),
                Long.class
        );

        return total != null ? total : 0;
    }

    @Override
    public int getJoursConsecutifs(long utilisateurId) {
        String sql = "WITH RECURSIVE jours_consecutifs AS (" +
                "  SELECT date_recompense, 1 as consecutive_days " +
                "  FROM recompenses_quotidiennes " +
                "  WHERE utilisateur_id = :utilisateurId " +
                "    AND date_recompense = CURRENT_DATE " +
                "  UNION ALL " +
                "  SELECT r.date_recompense, jc.consecutive_days + 1 " +
                "  FROM recompenses_quotidiennes r " +
                "  INNER JOIN jours_consecutifs jc ON r.date_recompense = jc.date_recompense - INTERVAL 1 DAY " +
                "  WHERE r.utilisateur_id = :utilisateurId " +
                ") " +
                "SELECT MAX(consecutive_days) FROM jours_consecutifs";

        try {
            Integer jours = namedParameterJdbcTemplate.queryForObject(
                    sql,
                    new MapSqlParameterSource("utilisateurId", utilisateurId),
                    Integer.class
            );
            return jours != null ? jours : 0;
        } catch (Exception e) {
            // Version simplifiée si la requête récursive ne fonctionne pas
            return getJoursConsecutifsSimple(utilisateurId);
        }
    }

    private int getJoursConsecutifsSimple(long utilisateurId) {
        String sql = "SELECT COUNT(*) FROM (" +
                "  SELECT date_recompense, " +
                "         date_recompense - ROW_NUMBER() OVER (ORDER BY date_recompense) * INTERVAL '1' DAY as grp " +
                "  FROM recompenses_quotidiennes " +
                "  WHERE utilisateur_id = :utilisateurId " +
                ") t " +
                "GROUP BY grp " +
                "ORDER BY COUNT(*) DESC " +
                "LIMIT 1";

        try {
            Integer jours = namedParameterJdbcTemplate.queryForObject(
                    sql,
                    new MapSqlParameterSource("utilisateurId", utilisateurId),
                    Integer.class
            );
            return jours != null ? jours : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public LocalDate getDerniereDateRecompense(long utilisateurId) {
        String sql = "SELECT MAX(date_recompense) FROM recompenses_quotidiennes " +
                "WHERE utilisateur_id = :utilisateurId";

        try {
            return namedParameterJdbcTemplate.queryForObject(
                    sql,
                    new MapSqlParameterSource("utilisateurId", utilisateurId),
                    LocalDate.class
            );
        } catch (Exception e) {
            return null;
        }
    }
}