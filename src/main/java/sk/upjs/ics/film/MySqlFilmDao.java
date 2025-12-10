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

    private final ResultSetExtractor<List<Film>> resultSetExtractor = rs -> {
        var filmy = new ArrayList<Film>();
        while (rs.next()) {
            var film = Film.fromResultSet(rs);
            filmy.add(film);
        }
        return filmy;
    };

    private final String selectFilmyQuery = "SELECT f.id, f.nazov, f.rok_vydania, f.dlzka_filmu, z.id z_id, z.nazov z_nazov, k.id k_id, k.krajina k_krajina " +
            "FROM film f " + "JOIN zaner z ON z.id = f.zaner_id " + "JOIN krajina_povodu k ON k.id = f.krajina_povodu_id ";

    @Override
    public void vytvorFilm(Film film) {
        var query = "INSERT INTO film(nazov, rok_vydania, dlzka_filmu, zaner_id, krajina_povodu_id) " + "VALUES(?,?,?,?,?)";
//        if(film.getId() != null){
//            throw new IllegalArgumentException("Film id is already set.");
//        }
        Long id = jdbcOperations.queryForObject(query,Long.class, film.getNazov(), film.getRokVydania(),
                film.getDlzkaFilmu(), film.getZaner().getId(), film.getKrajinaPovodu().getId());
        film.setId(id);
    }

    @Override
    public List<Film> findAll() {
        return jdbcOperations.query(selectFilmyQuery,resultSetExtractor);
    }

    @Override
    public List<Film> najdiVsetkyZoZoznamu(Long zoznamId) {
        return jdbcOperations.query(selectFilmyQuery+ "join filmy_v_zozname fz on fz.film_id = f.id" +
                " where fz.zoznam_filmov_id = ?", resultSetExtractor, zoznamId);
    }

    @Override
    public Film najdiPodlaId(Long idFilmu) {
        return (Film) jdbcOperations.query(selectFilmyQuery+" WHERE f.id = ?", resultSetExtractor, idFilmu);
    }

    //upravFilm

}
