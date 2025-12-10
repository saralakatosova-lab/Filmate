package sk.upjs.ics.film;

import lombok.Data;
import sk.upjs.ics.interpretVoFilme.InterpretVoFilme;
import sk.upjs.ics.krajina.Krajina;
import sk.upjs.ics.zaner.Zaner;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class Film {
    private long id;
    private String nazov;
    private int rokVydania;
    private LocalTime dlzkaFilmu;
    private Zaner zaner;
    private Krajina krajinaPovodu;
    private List<InterpretVoFilme> interpreti;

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
        film.setZaner(Zaner.fromResultSet(rs,"z_"));
        film.setKrajinaPovodu(Krajina.fromResultSet(rs, "k_"));
        film.setInterpreti(new ArrayList<>());
        return film;
    }
}
