package sk.upjs.ics.videnyFilm;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.security.Auth;

import java.util.ArrayList;
import java.util.List;

public class MySqlVidenyFilm implements VidenyFilmDao{
    private final JdbcOperations jdbcOperations;
    public MySqlVidenyFilm(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    private final String selectFilmyQuery = "SELECT vf.id, vf.pouzivatel_id, f.id AS f_id, f.nazov f_nazov, f.rok_vydania f_rok_vydania, " +
            "f.dlzka_filmu f_dlzka_filmu, z.id z_id, z.nazov z_nazov, k.id k_id, k.krajina k_krajina, " +
            "vf.cas_pozretia, vf.hodnotenie, vf.poznamky " +
            "FROM videny_film vf "+
            "JOIN film f ON vf.film_id = f.id "
            + "JOIN zaner z ON z.id = f.zaner_id " +
            "JOIN krajina_povodu k ON k.id = f.krajina_povodu_id ";;

    private final ResultSetExtractor<List<VidenyFilm>> resultSetExtractor = rs -> {
        var videneFilmy = new ArrayList<VidenyFilm>();
        while (rs.next()) {
            var vFilm = new VidenyFilm();
            vFilm.setId(rs.getLong("id"));
            vFilm.setPouzivatelId(rs.getLong("pouzivatel_id"));
            vFilm.setFilm(Film.fromResultSet(rs,"f_"));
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
                "WHERE vf.pouzivatel_id = ?" , resultSetExtractor,id);
    }

    @Override
    public Long vyberNajvacsieId() {
        return jdbcOperations.queryForObject("SELECT MAX(id) FROM videny_film WHERE id > 0", Long.class);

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

    //update

}
