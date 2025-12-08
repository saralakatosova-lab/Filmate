package sk.upjs.ics.zoznamFilmov;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import sk.upjs.ics.pouzivatel.Pouzivatel;

import java.util.ArrayList;
import java.util.List;

public class MySqlZoznamFilmovDao implements ZoznamFilmovDao{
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
            "JOIN sprava_zoznamov sz ON zf.id = sz.zoznam_filmov_id " +
            "WHERE sz.pouzivatel_id = ? AND sz.zobrazene = 1";

    @Override
    public List<ZoznamFilmov> findAllById(Long id) {
        return jdbcOperations.query(selectZoznamyQuery, resultSetExtractor,id);
    }
}
