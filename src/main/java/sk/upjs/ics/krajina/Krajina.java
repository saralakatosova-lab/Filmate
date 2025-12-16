package sk.upjs.ics.krajina;

import lombok.Data;

import java.sql.ResultSet;
import java.sql.SQLException;

@Data
public class Krajina {
    private Long id;
    private String krajina;

    public static Krajina fromResultSet(ResultSet rs) throws SQLException {
        return fromResultSet(rs, "");
    }

    public static Krajina fromResultSet(ResultSet rs, String aliasPrefix) throws SQLException {
        var id = rs.getLong(aliasPrefix + "id");
        if (rs.wasNull()) {
            return null;
        }

        var krajina = new Krajina();
        krajina.setId(id);
        krajina.setKrajina(rs.getString(aliasPrefix+"krajina"));

        return krajina;
    }

    @Override
    public String toString(){
        return krajina;
    }
}
