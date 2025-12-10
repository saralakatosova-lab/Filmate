package sk.upjs.ics.videnyFilm;

import lombok.Data;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.krajina.Krajina;
import sk.upjs.ics.zaner.Zaner;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Data
public class VidenyFilm {
    private long id;
    private long pouzivatelId;
    private Film film;
    private LocalDateTime casPozretia;
    private int hodnotenie; //obmedzenia na hodnoty <0,5>
    private String poznamky;

    public static VidenyFilm fromResultSet(ResultSet rs) throws SQLException {
        return fromResultSet(rs, "");
    }

    public static VidenyFilm fromResultSet(ResultSet rs, String aliasPrefix) throws SQLException {
        var id = rs.getLong(aliasPrefix + "id");
        if (rs.wasNull()) {
            return null;
        }

        var vFilm = new VidenyFilm();
        vFilm.setId(id);
        vFilm.setPouzivatelId(rs.getLong(aliasPrefix+"pouzivatel_id"));
        vFilm.setFilm(Film.fromResultSet(rs,"f_"));
        vFilm.setCasPozretia(rs.getTimestamp(aliasPrefix+"cas_pozretia").toLocalDateTime());
        vFilm.setHodnotenie(rs.getInt(aliasPrefix+"hodnotenie"));
        vFilm.setPoznamky(rs.getString(aliasPrefix+"poznamky"));

        return vFilm;
    }
}
