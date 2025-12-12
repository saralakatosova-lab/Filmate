package sk.upjs.ics.film;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import lombok.Getter;
import lombok.Setter;
import sk.upjs.ics.Factory;
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.videnyFilm.VidenyFilm;
import sk.upjs.ics.videnyFilm.VidenyFilmDao;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FilmyVZoznameModel {

    @Getter
    private ZoznamFilmov zf = null;
    private final Map<Film, BooleanProperty> videnyFilm = new HashMap<>();
    private final VidenyFilmDao videnyFilmDao = Factory.INSTANCE.getVidenyFilmDao();

    @Setter @Getter
    private Film pridanyFilm;


    public void nacitaj(ZoznamFilmov aktualnyZoznamFilmov) {
        this.zf = aktualnyZoznamFilmov;

        Set<Long> videneIds = new HashSet<>();
        for (VidenyFilm vf : videnyFilmDao.findVideneFilmyPouzivatela(Auth.INSTANCE.getAktualnyPouzivatel().getId())) {
            videneIds.add(vf.getFilm().getId());
        }

        for (Film f : aktualnyZoznamFilmov.getZoznamFilmov()) {
            boolean videny = videneIds.contains(f.getId());
            videnyFilm.put(f, new SimpleBooleanProperty(videny));
        }
    }

    public BooleanProperty videnyFilm(Film film) {
        return videnyFilm.get(film);
    }
}
