package sk.upjs.ics.zoznamFilmov;

import lombok.Data;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.pouzivatel.Pouzivatel;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Data
public class ZoznamFilmov {
    private long id;
    private String nazov;
    private String popis;
    private List<Film> zoznamFilmov;
    private List<Pouzivatel> zoznamPouzivatelov;

    public static ZoznamFilmov fromResultSet(ResultSet rs) throws SQLException {
        return fromResultSet(rs, "");
    }

    public static ZoznamFilmov fromResultSet(ResultSet rs, String aliasPrefix) throws SQLException {
        var id = rs.getLong(aliasPrefix + "id");
        if (rs.wasNull()) {
            return null;
        }

        var zoznam = new ZoznamFilmov();
        zoznam.setId(id);
        zoznam.setNazov(rs.getString(aliasPrefix+"nazov"));
        zoznam.setPopis(rs.getString(aliasPrefix+"popis"));
        zoznam.setZoznamFilmov(new ArrayList<>());
        zoznam.setZoznamPouzivatelov(new ArrayList<>());
        return zoznam;
    }
}
