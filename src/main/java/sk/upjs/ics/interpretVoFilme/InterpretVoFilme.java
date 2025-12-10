package sk.upjs.ics.interpretVoFilme;

import lombok.Data;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.interpret.Interpret;

import java.sql.ResultSet;
import java.sql.SQLException;

@Data
public class InterpretVoFilme {
    private Long id;
    private Interpret interpret;
    private String rola;

    public static InterpretVoFilme fromResultSet(ResultSet rs) throws SQLException {
        return fromResultSet(rs, "");
    }

    public static InterpretVoFilme fromResultSet(ResultSet rs, String aliasPrefix) throws SQLException {
        var id = rs.getLong(aliasPrefix + "id");
        if (rs.wasNull()) {
            return null;
        }

        var interpret = new InterpretVoFilme();
        interpret.setId(id);
        interpret.setInterpret(Interpret.fromResultSet(rs, "i_"));
        interpret.setRola(rs.getString(aliasPrefix+"rola"));

        return interpret;
    }
}
