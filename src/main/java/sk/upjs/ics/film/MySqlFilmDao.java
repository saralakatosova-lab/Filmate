package sk.upjs.ics.film;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Time;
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

    private final String selectFilmyQuery = "SELECT f.id, f.nazov, f.rok_vydania, f.dlzka_filmu, z.id z_id, " +
            "z.nazov z_nazov, k.id k_id, k.krajina k_krajina " +
            "FROM film f " + "JOIN zaner z ON z.id = f.zaner_id " + "JOIN krajina_povodu k ON k.id = f.krajina_povodu_id ";

    @Override
    public void vytvorFilm(Film film) {
        var query = "INSERT INTO film(nazov, rok_vydania, dlzka_filmu, zaner_id, krajina_povodu_id) " + "VALUES(?,?,?,?,?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcOperations.update(connection->{
            PreparedStatement ps = connection.prepareStatement(
                    query, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, film.getNazov());
            ps.setInt(2, film.getRokVydania());
            ps.setTime(3, Time.valueOf(film.getDlzkaFilmu()));
            ps.setLong(4, film.getZaner().getId());
            ps.setLong(5,film.getKrajinaPovodu().getId());
            return ps;}, keyHolder);

        long id = keyHolder.getKey().longValue();

        film.setId(id);
    }

    @Override
    public List<Film> findAll() {
        return jdbcOperations.query(selectFilmyQuery + "ORDER BY f.nazov, f.rok_vydania",resultSetExtractor);
    }

    @Override
    public List<Film> najdiVsetkyZoZoznamu(Long zoznamId) {
        return jdbcOperations.query(selectFilmyQuery+ "join filmy_v_zozname fz on fz.film_id = f.id" +
                " where fz.zoznam_filmov_id = ?" + " ORDER BY f.nazov, f.rok_vydania", resultSetExtractor, zoznamId);
    }

    @Override
    public Film najdiPodlaId(Long idFilmu) {
        return (jdbcOperations.query(selectFilmyQuery+" WHERE f.id = ?", resultSetExtractor, idFilmu)).getFirst();
    }

    @Override
    public Film najdiPodlaNazvuARoku(String nazov, Integer rok) {
        List<Film> films = jdbcOperations.query(selectFilmyQuery+" WHERE f.nazov = ? AND f.rok_vydania = ?", resultSetExtractor, nazov, rok);
        if(films == null || films.isEmpty()){
            return null;
        } else {
            return films.getFirst();
        }
    }

    @Override
    public List<Film> najdiVsetkyFilmyUlozeneVZoznamochPouzivatela(Long pouzivatelId) {
        return jdbcOperations.query("SELECT DISTINCT" +
                " f.id, f.nazov, f.rok_vydania, f.dlzka_filmu," +
                " z.id AS z_id, z.nazov AS z_nazov," +
                " k.id AS k_id, k.krajina AS k_krajina" +
                " FROM film f" +
                " JOIN zaner z ON z.id = f.zaner_id" +
                " JOIN krajina_povodu k ON k.id = f.krajina_povodu_id" +
                " JOIN filmy_v_zozname fvz ON fvz.film_id = f.id" +
                " JOIN sprava_zoznamov sz ON sz.zoznam_filmov_id = fvz.zoznam_filmov_id" +
                " WHERE sz.pouzivatel_id = ?", resultSetExtractor,pouzivatelId);
    }

    @Override
    public List<Film> filtrujPodlaZanerId(Long zanerId) {
        return jdbcOperations.query(selectFilmyQuery + " WHERE z.id = ?", resultSetExtractor, zanerId);
    }

    @Override
    public List<Film> filtrujPodlaKrajinaId(Long krajinaId) {
        return jdbcOperations.query(selectFilmyQuery + " WHERE k.id = ?", resultSetExtractor, krajinaId);
    }

    @Override
    public List<Film> filtrujPodlaRoku(Integer rok) {
        return jdbcOperations.query(selectFilmyQuery + " WHERE f.rok_vydania = ?", resultSetExtractor, rok);
    }

    //upravFilm
}
