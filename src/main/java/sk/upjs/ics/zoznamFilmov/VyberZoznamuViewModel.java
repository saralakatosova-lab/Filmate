package sk.upjs.ics.zoznamFilmov;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import sk.upjs.ics.Factory;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.videnyFilm.VidenyFilm;

import java.util.HashMap;

import java.util.Map;


public class VyberZoznamuViewModel {
    private final Map<ZoznamFilmov, BooleanProperty> zobrazeneZoznamy = new HashMap<>();
    private final ZoznamFilmovDao zoznamFilmovDao = Factory.INSTANCE.getZoznamFilmovDao();

    public void nacitaj() {
        for (ZoznamFilmov zf : zoznamFilmovDao.findAllByPouzivatelId(Auth.INSTANCE.getAktualnyPouzivatel().getId())) {
            boolean zobrazeny = zoznamFilmovDao.findAllZobrazenePouzivatelom(Auth.INSTANCE.getAktualnyPouzivatel().getId()).contains(zf);
            zobrazeneZoznamy.put(zf, new SimpleBooleanProperty(zobrazeny));
        }
    }

    public BooleanProperty zobrazeneZoznamy(ZoznamFilmov zf) {
        return zobrazeneZoznamy.get(zf);
    }
}
