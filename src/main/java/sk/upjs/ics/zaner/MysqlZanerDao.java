package sk.upjs.ics.zaner;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import sk.upjs.ics.interpret.Interpret;

import java.util.ArrayList;
import java.util.List;

public class MysqlZanerDao implements ZanerDao{
    private final JdbcOperations jdbcOperations;

    public MysqlZanerDao(JdbcOperations jdbcOperations) {this.jdbcOperations = jdbcOperations;}

    private final ResultSetExtractor<List<Zaner>> resultSetExtractor = rs -> {
        var zanre = new ArrayList<Zaner>();
        while (rs.next()) {
            zanre.add(Zaner.fromResultSet(rs));
        }
        return zanre;
    };

    @Override
    public List<Zaner> findAll() {
        return jdbcOperations.query("SELECT id, nazov FROM zaner ORDER BY nazov", resultSetExtractor);
    }
}
