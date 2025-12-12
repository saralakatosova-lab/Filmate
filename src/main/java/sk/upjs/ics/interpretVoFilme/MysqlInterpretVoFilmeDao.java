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

    private final String queryInterpret = "SELECT ivf.id, ivf.film_id, ivf.interpret_id, ivf.rola, i.id i_id, i.meno i_meno, i.priezvisko i_priezvisko FROM interpreti_vo_filme ivf"
            + " JOIN interpret i ON i.id = ivf.interpret_id";

    @Override
    public void vytvorInterpretaVoFilme(Long filmId, List<Interpret> interpreti, Rola rola) {
        for(var interpret: interpreti){
            jdbcOperations.update("INSERT INTO interpreti_vo_filme (film_id, interpret_id, rola)" + " VALUES (?,?,?)", filmId, interpret.getId(), rola.toString());
        }
    }

    @Override
    public InterpretVoFilme najdiPodlaId(Long idInterpretaVoFilme) {
       return jdbcOperations.query(queryInterpret + " WHERE ivf.id = ?", resultSetExtractor, idInterpretaVoFilme).getFirst();
    }

    @Override
    public List<InterpretVoFilme> najdiInterpretovFilmu(Long filmId) {
        return jdbcOperations.query(queryInterpret + " WHERE ivf.film_id = ?" + " ORDER BY i_priezvisko, i_meno", resultSetExtractor, filmId);
    }
}
