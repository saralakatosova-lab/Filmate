package sk.upjs.ics.videnyFilm;

import lombok.Data;
import sk.upjs.ics.film.Film;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;


@Data
public class VidenyFilm {
    private long id;
    private long pouzivatelId;
    private Film film;
    private LocalDate datumPozretia;
    private int hodnotenie;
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
        vFilm.setDatumPozretia(rs.getTimestamp(aliasPrefix+"datum_pozretia").toLocalDateTime().toLocalDate());
        vFilm.setHodnotenie(rs.getInt(aliasPrefix+"hodnotenie"));
        vFilm.setPoznamky(rs.getString(aliasPrefix+"poznamky"));

        return vFilm;
    }
}
