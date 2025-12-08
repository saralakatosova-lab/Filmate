package sk.upjs.ics.film;

import lombok.Data;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.List;

@Data
public class Film {
    private long id;
    private String nazov;
    private int rokVydania;
    private LocalTime dlzkaFilmu; //???
    private long zanerId;
    private long krajinaPovoduId;

    public static Film fromResultSet(ResultSet rs) throws SQLException {
        return fromResultSet(rs, "");
    }

    public static Film fromResultSet(ResultSet rs, String aliasPrefix) throws SQLException {
        var id = rs.getLong(aliasPrefix + "id");
        if (rs.wasNull()) {
            return null;
        }

        var film = new Film();
        film.setId(id);
        film.setNazov(rs.getString(aliasPrefix+"nazov"));
        film.setRokVydania(rs.getInt(aliasPrefix+"rok_vydania"));
        film.setDlzkaFilmu(rs.getTime(aliasPrefix + "dlzka_filmu").toLocalTime());
        film.setZanerId(rs.getLong(aliasPrefix+"zaner_id"));
        film.setKrajinaPovoduId(rs.getLong(aliasPrefix+"krajina_povodu_id"));
        return film;
    }
}
