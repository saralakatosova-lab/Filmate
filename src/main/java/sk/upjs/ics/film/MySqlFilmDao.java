package sk.upjs.ics.film;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.util.ArrayList;
import java.util.List;

public class MySqlFilmDao implements FilmDao{
    private final JdbcOperations jdbcOperations;
    public MySqlFilmDao(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    private final String selectFilmyQuery = "SELECT f.id, f.nazov, f.rok_vydania, f.dlzka_filmu, f.zaner_id, f.krajina_povodu_id " +
            "FROM film f ";

    private final ResultSetExtractor<List<Film>> resultSetExtractor = rs -> {
        var filmy = new ArrayList<Film>();
        while (rs.next()) {
            var film = Film.fromResultSet(rs);
            filmy.add(film);
        }
        return filmy;
    };

    @Override
    public List<Film> findAll() {
        return jdbcOperations.query(selectFilmyQuery,resultSetExtractor);
    }

    @Override
    public List<Film> najdiVsetkyZoZoznamu(Long zoznamId) {
        return jdbcOperations.query(selectFilmyQuery+ "join filmy_v_zozname fz on fz.film_id = f.id" +
                " where fz.zoznam_filmov_id = ?", resultSetExtractor, zoznamId);
    }


}
