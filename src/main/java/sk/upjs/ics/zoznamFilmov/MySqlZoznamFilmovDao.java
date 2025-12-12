package sk.upjs.ics.zoznamFilmov;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.pouzivatel.Pouzivatel;
import sk.upjs.ics.security.Auth;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MySqlZoznamFilmovDao implements ZoznamFilmovDao {
    private final JdbcOperations jdbcOperations;

    public MySqlZoznamFilmovDao(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    private final ResultSetExtractor<List<ZoznamFilmov>> resultSetExtractor = rs -> {
        var zoznamyFilmov = new ArrayList<ZoznamFilmov>();
        while (rs.next()) {
            var zoznam = ZoznamFilmov.fromResultSet(rs);
            zoznamyFilmov.add(zoznam);
        }
        return zoznamyFilmov;
    };

    private final String selectZoznamyQuery = "SELECT zf.id, zf.nazov, zf.popis " +
            "FROM zoznam_filmov zf " ;

    @Override
    public ZoznamFilmov vytvorNovyZoznam(String nazov, String popis) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcOperations.update(connection->{
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO zoznam_filmov(nazov, popis)" + " VALUES (?,?)", Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, nazov);
            ps.setString(2, popis);
            return ps;}, keyHolder);

        long id = keyHolder.getKey().longValue();

        var zoznam = new ZoznamFilmov();
        zoznam.setId(id);
        zoznam.setNazov(nazov);
        zoznam.setPopis(popis);

        return zoznam;
    }

    @Override
    public void pridajZoznamuFilmy(ZoznamFilmov zf, List<Film> filmy) {
        for (var film : filmy) {
            jdbcOperations.update("INSERT INTO filmy_v_zozname(zoznam_filmov_id, film_id) " +
                    "VALUES (?,?)", zf.getId(), film.getId());
        }
        zf.setZoznamFilmov(filmy);
    }

    @Override
    public void pridajFilmDoZoznamu(ZoznamFilmov zf, Film film) {
        jdbcOperations.update("INSERT INTO filmy_v_zozname(zoznam_filmov_id, film_id) " +
                "VALUES (?,?)", zf.getId(), film.getId());
        zf.getZoznamFilmov().add(film);
    }

    @Override
    public ZoznamFilmov najdiPodlaId(Long idZoznamu) {
        List<ZoznamFilmov> zoznam = jdbcOperations.query(selectZoznamyQuery + "WHERE id = ?", resultSetExtractor, idZoznamu);
        return zoznam.getFirst();
    }

    @Override
    public void odstranFilmZoZoznamu(ZoznamFilmov zoznam, Film film) {
        jdbcOperations.update("DELETE FROM filmy_v_zozname" + " WHERE zoznam_filmov_id = ? and film_id = ? ", zoznam.getId(), film.getId());
        zoznam.getZoznamFilmov().remove(film);
    }
}
