package sk.upjs.ics.interpret;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MysqlInterpretDao implements InterpretDao{
    private final JdbcOperations jdbcOperations;

    public MysqlInterpretDao(JdbcOperations jdbcOperations) {this.jdbcOperations = jdbcOperations;}

    private final ResultSetExtractor<List<Interpret>> resultSetExtractor = rs -> {
        var interpreti = new ArrayList<Interpret>();
        while (rs.next()) {
            interpreti.add(Interpret.fromResultSet(rs));
        }
        return interpreti;
    };

    private final String queryInterpret = "SELECT id, meno, priezvisko FROM interpret";

    @Override
    public void vytvorInterpreta(Interpret interpret) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcOperations.update(connection->{
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO interpret (meno, priezvisko)" + " VALUES (?,?)", Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, interpret.getMeno());
            ps.setString(2, interpret.getPriezvisko());
            return ps;}, keyHolder);

        long id = keyHolder.getKey().longValue();

        interpret.setId(id);
    }

    @Override
    public List<Interpret> findAll() {
        return jdbcOperations.query(queryInterpret + " ORDER BY priezvisko, meno",resultSetExtractor);
    }

    @Override
    public Interpret findById(Long idInterpreta) {
        return jdbcOperations.query(queryInterpret +" WHERE id = ?" ,resultSetExtractor, idInterpreta).getFirst();
    }

    @Override
    public Interpret najdiInterpreta(String meno, String priezvisko) {
        List<Interpret> i = jdbcOperations.query(queryInterpret +" WHERE meno = ? AND priezvisko = ?" ,resultSetExtractor, meno,priezvisko);
        if(i == null || i.isEmpty()){
            return null;
        }else {
            return i.getFirst();
        }
    }


}
