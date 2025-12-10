package sk.upjs.ics.spravaZoznamov;

import lombok.Data;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.videnyFilm.VidenyFilm;

import java.sql.ResultSet;
import java.sql.SQLException;

@Data
public class SpravaZoznamov {
    private Long id;
    private Long pouzivatelId;
    private Long zoznamId;
    private boolean vlastnik;
    private boolean zobrazene;
    private boolean zdielane;

    public static SpravaZoznamov fromResultSet(ResultSet rs) throws SQLException {
        return fromResultSet(rs, "");
    }

    public static SpravaZoznamov fromResultSet(ResultSet rs, String aliasPrefix) throws SQLException {
        var id = rs.getLong(aliasPrefix + "id");
        if (rs.wasNull()) {
            return null;
        }

        var spravaZoznamov = new SpravaZoznamov();
        spravaZoznamov.setId(id);
        spravaZoznamov.setPouzivatelId(rs.getLong(aliasPrefix+"pouzivatel_id"));
        spravaZoznamov.setZoznamId(rs.getLong(aliasPrefix+"zoznam_id"));
        spravaZoznamov.setVlastnik(rs.getBoolean(aliasPrefix+"vlastnik"));
        spravaZoznamov.setZobrazene(rs.getBoolean(aliasPrefix+"zobrazene"));
        spravaZoznamov.setZdielane(rs.getBoolean(aliasPrefix+"zdielane"));

        return spravaZoznamov;
    }
}
