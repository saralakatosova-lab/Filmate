package sk.upjs.ics.zaner;


import lombok.Data;

import java.sql.ResultSet;
import java.sql.SQLException;

@Data
public class Zaner {
    private Long id;
    private String nazov;

    public static Zaner fromResultSet(ResultSet rs) throws SQLException {
        return fromResultSet(rs, "");
    }

    public static Zaner fromResultSet(ResultSet rs, String aliasPrefix) throws SQLException {
        var id = rs.getLong(aliasPrefix + "id");
        if (rs.wasNull()) {
            return null;
        }

        var zaner = new Zaner();
        zaner.setId(id);
        zaner.setNazov(rs.getString(aliasPrefix+"nazov"));

        return zaner;
    }

    @Override
    public String toString(){
        return nazov;
    }
}
