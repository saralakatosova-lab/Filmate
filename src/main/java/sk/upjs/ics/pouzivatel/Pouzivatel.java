package sk.upjs.ics.pouzivatel;

import lombok.Data;

import java.sql.ResultSet;
import java.sql.SQLException;

@Data
public class Pouzivatel {
    private long id;
    private String username;

    public static Pouzivatel fromResultSet(ResultSet rs) throws SQLException {
        return fromResultSet(rs, "");
    }

    public static Pouzivatel fromResultSet(ResultSet rs, String aliasPrefix) throws SQLException {
        var id = rs.getLong(aliasPrefix + "id");
        if (rs.wasNull()) {
            return null;
        }

        var pouzivatel = new Pouzivatel();
        pouzivatel.setId(id);
        pouzivatel.setUsername(rs.getString(aliasPrefix+"username"));
        return pouzivatel;
    }
}

