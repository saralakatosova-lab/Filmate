package sk.upjs.ics.videnyFilm;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import sk.upjs.ics.security.Auth;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MySqlVidenyFilm implements VidenyFilmDao{
    private final JdbcOperations jdbcOperations;
    public MySqlVidenyFilm(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    private final String selectFilmyQuery = "SELECT vf.id, vf.pouzivatel_id, f.id AS f_id, f.nazov f_nazov, f.rok_vydania f_rok_vydania, " +
            "f.dlzka_filmu f_dlzka_filmu, z.id z_id, z.nazov z_nazov, k.id k_id, k.krajina k_krajina, " +
            "vf.datum_pozretia, vf.hodnotenie, vf.poznamky " +
            "FROM videny_film vf "+
            "JOIN film f ON vf.film_id = f.id "
            + "JOIN zaner z ON z.id = f.zaner_id " +
            "JOIN krajina_povodu k ON k.id = f.krajina_povodu_id ";;

    private final ResultSetExtractor<List<VidenyFilm>> resultSetExtractor = rs -> {
        var videneFilmy = new ArrayList<VidenyFilm>();
        while (rs.next()) {
            var vFilm = VidenyFilm.fromResultSet(rs);
            videneFilmy.add(vFilm);
        }
        return videneFilmy;
    };


    @Override
    public void pridatNovyVidenyFilm(VidenyFilm vf) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcOperations.update(connection->{
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO videny_film(id, pouzivatel_id, film_id, datum_pozretia, hodnotenie, poznamky) VALUES (?, ?, ?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1,  vf.getId());
            ps.setLong(2,Auth.INSTANCE.getAktualnyPouzivatel().getId());
            ps.setLong(3,vf.getFilm().getId());
            ps.setDate(4, java.sql.Date.valueOf(vf.getDatumPozretia()));
            ps.setInt(5, vf.getHodnotenie());
            ps.setString(6, vf.getPoznamky());
            return ps;}, keyHolder);

        long id = keyHolder.getKey().longValue();
        vf.setId(id);
    }

    @Override
    public List<VidenyFilm> findVideneFilmyPouzivatela(long id) {
        return jdbcOperations.query(selectFilmyQuery +
                "WHERE vf.pouzivatel_id = ?" + " ORDER BY f_nazov, f_rok_vydania, vf.hodnotenie", resultSetExtractor,id);
    }

    @Override
    public VidenyFilm findById(Long idVidenyFilm) {
        return jdbcOperations.query(selectFilmyQuery +
                "WHERE vf.id = ?" , resultSetExtractor,idVidenyFilm).getFirst();
    }

//    @Override
//    public Long vyberNajvacsieId() {
//        return jdbcOperations.queryForObject("SELECT MAX(id) FROM videny_film WHERE id > 0", Long.class);
//
//    }


    //update

}
