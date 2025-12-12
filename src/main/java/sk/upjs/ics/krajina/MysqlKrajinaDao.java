package sk.upjs.ics.krajina;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.util.ArrayList;
import java.util.List;

public class MysqlKrajinaDao implements KrajinaDao{
    private final JdbcOperations jdbcOperations;

    public MysqlKrajinaDao(JdbcOperations jdbcOperations) {this.jdbcOperations = jdbcOperations;}
    private final ResultSetExtractor<List<Krajina>> resultSetExtractor = rs -> {
        var krajina = new ArrayList<Krajina>();
        while (rs.next()) {
            krajina.add(Krajina.fromResultSet(rs));
        }
        return krajina;
    };

    @Override
    public List<Krajina> findAll() {
        return jdbcOperations.query("SELECT id, krajina FROM krajina_povodu ORDER BY krajina", resultSetExtractor);
    }
}
