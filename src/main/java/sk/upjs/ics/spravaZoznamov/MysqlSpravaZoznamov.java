package sk.upjs.ics.spravaZoznamov;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import sk.upjs.ics.pouzivatel.Pouzivatel;
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;

import java.util.ArrayList;
import java.util.List;

public class MysqlSpravaZoznamov implements SpravaZoznamovDao{
    private final JdbcOperations jdbcOperations;

    public MysqlSpravaZoznamov(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    private final ResultSetExtractor<List<SpravaZoznamov>> resultSetExtractor = rs -> {
        var spravaZoznamov = new ArrayList<SpravaZoznamov>();
        while (rs.next()) {
            var sprava = SpravaZoznamov.fromResultSet(rs);
            spravaZoznamov.add(sprava);
        }
        return spravaZoznamov;
    };

    private final String selectZoznamyQuery = "SELECT sz.id, sz.pouzivatel_id, sz.zoznam_filmov_id, sz.vlastnik, sz.zobrazene, sz.zdielane " +
            "FROM sprava_zoznamov sz" ;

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

    @Override
    public void zdielajZoznam(Long zoznamId, Long pouzivatelId) {
        jdbcOperations.update("INSERT INTO sprava_zoznamov(pouzivatel_id, zoznam_filmov_id, vlastnik, zobrazene, zdielane) " +
                "VALUES (?,?,?,?,?)", pouzivatelId, zoznamId, 0, 0, 1);
    }

    @Override
    public List<SpravaZoznamov> findAllZobrazenePouzivatelom(Long id) {
        return jdbcOperations.query(selectZoznamyQuery +
                " WHERE sz.pouzivatel_id = ? AND sz.zobrazene = 1", resultSetExtractor, id);
    }

    @Override
    public List<SpravaZoznamov> findAllByPouzivatelId(Long id) {
        return jdbcOperations.query(selectZoznamyQuery +
                " WHERE sz.pouzivatel_id = ?", resultSetExtractor, id);
    }

    @Override
    public SpravaZoznamov najdiZoznamNaSpravu(Long zoznamId, Long pouzivatelId) {
        List<SpravaZoznamov> spravaZoznamovList = jdbcOperations.query(selectZoznamyQuery + " WHERE zoznam_filmov_id = ? and pouzivatel_id = ?", resultSetExtractor, zoznamId, pouzivatelId);
        if(spravaZoznamovList.isEmpty()){
            return null;
        }
        return spravaZoznamovList.getFirst();
    }

    @Override
    public Long najdiVlastnikaZoznamu(Long zoznamId) {
        return jdbcOperations.queryForObject("SELECT pouzivatel_id FROM sprava_zoznamov " +
                "WHERE zoznam_filmov_id = ? AND vlastnik = 1", Long.class, zoznamId);
    }

    @Override
    public void zobrazenieZoznamu(int zobrazenie, Long id) {
        jdbcOperations.update("UPDATE sprava_zoznamov" + " SET zobrazene = ?" + " WHERE zoznam_filmov_id = ?", zobrazenie, id);
    }

    @Override
    public void vymazZoznamPouzivatelovi(Long spravaZoznamuId) {
        jdbcOperations.update("DELETE FROM sprava_zoznamov" +
                " WHERE id = ?", spravaZoznamuId);
    }

    @Override
    public void vymazZoznamVsetkymPouzivatelom(Long id) {
        jdbcOperations.update("DELETE FROM sprava_zoznamov" +
                " WHERE zoznam_filmov_id = ?", id);
    }
}
