package sk.upjs.ics.interpret;

import lombok.Data;

import java.sql.ResultSet;
import java.sql.SQLException;

@Data
public class Interpret {
    private Long id;
    private String meno;
    private String priezvisko;

    public static Interpret fromResultSet(ResultSet rs) throws SQLException {
        return fromResultSet(rs, "");
    }

    public static Interpret fromResultSet(ResultSet rs, String aliasPrefix) throws SQLException {
        var id = rs.getLong(aliasPrefix + "id");
        if (rs.wasNull()) {
            return null;
        }

        var interpret = new Interpret();
        interpret.setId(id);
        interpret.setMeno(rs.getString(aliasPrefix+"meno"));
        interpret.setPriezvisko(rs.getString(aliasPrefix+"priezvisko"));

        return interpret;
    }

    @Override
    public String toString(){
        return meno+" "+priezvisko;
    }
}
