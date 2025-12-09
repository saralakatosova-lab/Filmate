package sk.upjs.ics.zoznamFilmov;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.pouzivatel.Pouzivatel;
import sk.upjs.ics.security.Auth;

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
            "FROM zoznam_filmov zf " +
            "JOIN sprava_zoznamov sz ON zf.id = sz.zoznam_filmov_id ";


    @Override
    public List<ZoznamFilmov> findAllZobrazenePouzivatelom(Long id) {
        return jdbcOperations.query(selectZoznamyQuery +
                "WHERE sz.pouzivatel_id = ? AND sz.zobrazene = 1", resultSetExtractor, id);
    }

    @Override
    public List<ZoznamFilmov> findAllByPouzivatelId(Long id) {
        return jdbcOperations.query(selectZoznamyQuery +
                "WHERE sz.pouzivatel_id = ?", resultSetExtractor, id);
    }

    @Override
    public ZoznamFilmov vytvorNovyZoznam(String nazov, String popis) {
        Long id = jdbcOperations.queryForObject("INSERT INTO zoznam_filmov(nazov, popis)" + " VALUES (?,?)", Long.class, nazov, popis);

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
    public void nastavSpravuZoznamu(ZoznamFilmov zf, List<Pouzivatel> pouzivatelia) {
        zf.setZoznamPouzivatelov(pouzivatelia);
        jdbcOperations.update("INSERT INTO sprava_zoznamov(pouzivatel_id, zoznam_filmov_id, vlastnik, zobrazene, zdielane) " +
                "VALUES (?,?,?,?,?)", Auth.INSTANCE.getAktualnyPouzivatel().getId(), zf.getId(), 1, 1, 0);

        if (!pouzivatelia.isEmpty()) {
            for (Pouzivatel p : pouzivatelia) {
                jdbcOperations.update("INSERT INTO sprava_zoznamov(pouzivatel_id, zoznam_filmov_id, vlastnik, zobrazene, zdielane) " +
                        "VALUES (?,?,?,?,?)", p.getId(), zf.getId(), 0, 0, 1);
            }
        }

    }

//    @Override
//    public void vytvorNovyZoznam(Long idPouzivatela, ZoznamFilmov zf) {
//        jdbcOperations.update("INSERT INTO zoznam_filmov(nazov, popis)" + " VALUES (?,?)", zf.getNazov(), zf.getPopis());
//
//        for (var film : zf.getZoznamFilmov()) {
//            jdbcOperations.update("INSERT INTO filmy_v_zozname(zoznam_filmov_id, film_id) " +
//                    "VALUES (?,?)", zf.getId(), film.getId());
//        }
//
//        jdbcOperations.update("INSERT INTO sprava_zoznamov(pouzivatel_id, zoznam_filmov_id, vlastnik, zobrazene, zdielane) " +
//                "VALUES (?,?,?,?,?)", idPouzivatela, zf.getId(), 1, 1, 0);
//
//        if (!zf.getZoznamPouzivatelov().isEmpty()) {
//            for (Pouzivatel p : zf.getZoznamPouzivatelov()) {
//                jdbcOperations.update("INSERT INTO sprava_zoznamov(pouzivatel_id, zoznam_filmov_id, vlastnik, zobrazene, zdielane) " +
//                            "VALUES (?,?,?,?,?)", p.getId(), zf.getId(), 0, 0, 1);
//            }
//        }
//    }

    @Override
    public void vymazZoznam(Long id) {
        jdbcOperations.update("DELETE FROM sprava_zoznamov" +
                " WHERE pouzivatel_id = ? AND zoznam_id = ?", Auth.INSTANCE.getAktualnyPouzivatel().getId(), id);
    }

    @Override
    public void zobrazenieZoznamu(int zobrazenie, Long id) {
        jdbcOperations.update("UPDATE sprava_zoznamov" + " SET zobrazene = ?" + " WHERE zoznam_filmov_id = ?", zobrazenie, id);
    }
}
