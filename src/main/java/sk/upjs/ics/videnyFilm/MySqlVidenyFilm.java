package sk.upjs.ics.videnyFilm;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.pouzivatel.Pouzivatel;
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;

import java.util.ArrayList;
import java.util.List;

public class MySqlVidenyFilm implements VidenyFilmDao{
    private final JdbcOperations jdbcOperations;
    public MySqlVidenyFilm(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    private final String selectFilmyQuery = "SELECT vf.id, vf.pouzivatel_id, f.id AS film_id, f.nazov, f.rok_vydania, " +
            "f.dlzka_filmu, f.zaner_id, f.krajina_povodu_id, " +
            "vf.cas_pozretia, vf.hodnotenie, vf.poznamky " +
            "FROM film f ";

    private final ResultSetExtractor<List<VidenyFilm>> resultSetExtractor = rs -> {
        var videneFilmy = new ArrayList<VidenyFilm>();
        while (rs.next()) {
            var vFilm = new VidenyFilm();
            vFilm.setId(rs.getLong("id"));
            vFilm.setPouzivatelId(rs.getLong("pouzivatel_id"));

            var film = new Film();
            film.setId(rs.getLong("film_id"));
            film.setNazov(rs.getString("nazov"));
            film.setRokVydania(rs.getInt("rok_vydania"));
            film.setDlzkaFilmu(rs.getTime( "dlzka_filmu").toLocalTime());
            film.setZanerId(rs.getLong("zaner_id"));
            film.setKrajinaPovoduId(rs.getLong("krajina_povodu_id"));

            vFilm.setFilm(film);
            vFilm.setCasPozretia(rs.getTimestamp("cas_pozretia").toLocalDateTime());
            vFilm.setHodnotenie(rs.getInt("hodnotenie"));
            vFilm.setPoznamky(rs.getString("poznamky"));

            videneFilmy.add(vFilm);
        }
        return videneFilmy;
    };

    @Override
    public List<VidenyFilm> findVideneFilmyPouzivatela(long id) {
        return jdbcOperations.query(selectFilmyQuery +
                "JOIN videny_film vf ON vf.film_id = f.id " +
                "WHERE vf.pouzivatel_id = ?" , resultSetExtractor,id);
    }

    @Override
    public void pridatNovyVidenyFilm(VidenyFilm vf) {
        jdbcOperations.update(
                "INSERT INTO videny_film(id, pouzivatel_id, film_id, cas_pozretia, hodnotenie, poznamky) VALUES (?, ?, ?, ?, ?, ?)",
                vf.getId(),
                Auth.INSTANCE.getAktualnyPouzivatel().getId(),
                vf.getFilm().getId(),
                vf.getCasPozretia(),
                vf.getHodnotenie(),
                vf.getPoznamky()
        );
    }

    @Override
    public Long vyberNajvacsieId() {
        return jdbcOperations.queryForObject("SELECT MAX(id) FROM videny_film", Long.class);
    }


}
