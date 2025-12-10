package sk.upjs.ics.interpretVoFilme;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import sk.upjs.ics.interpret.Interpret;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MysqlInterpretVoFilmeDao implements InterpretVoFilmeDao{
    private final JdbcOperations jdbcOperations;

    public MysqlInterpretVoFilmeDao(JdbcOperations jdbcOperations) {this.jdbcOperations = jdbcOperations;}

    private final ResultSetExtractor<List<InterpretVoFilme>> resultSetExtractor = rs -> {
        var interpreti = new ArrayList<InterpretVoFilme>();
        while (rs.next()) {
            interpreti.add(InterpretVoFilme.fromResultSet(rs));
        }
        return interpreti;
    };

    private final String queryInterpret = "SELECT if.id, if.film_id, if.interpret_id, if.rola, i.id i_id, i.meno i_meno, i.priezvisko i_priezvisko FROM interpreti_vo_filme";

    @Override
    public void vytvorInterpretaVoFilme(Long filmId, InterpretVoFilme interpretVoFilme) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcOperations.update(connection->{
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO interpreti_vo_filme (film_id, interpret_id, rola)" + " VALUES (?,?,?)", Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, filmId);
            ps.setLong(2, interpretVoFilme.getInterpret().getId());
            ps.setString(3, interpretVoFilme.getRola().toString());
            return ps;}, keyHolder);

        long id = keyHolder.getKey().longValue();

        interpretVoFilme.setId(id);
    }

    @Override
    public InterpretVoFilme najdiPodlaId(Long idInterpretaVoFilme) {
       return jdbcOperations.query(queryInterpret + " WHERE if.id = ?", resultSetExtractor, idInterpretaVoFilme).getFirst();
    }

    @Override
    public List<InterpretVoFilme> najdiInterpretovFilmu(Long filmId) {
        return jdbcOperations.query(queryInterpret + " WHERE if.film_id = ?", resultSetExtractor, filmId);
    }
}
