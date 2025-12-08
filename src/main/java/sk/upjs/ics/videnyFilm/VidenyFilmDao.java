package sk.upjs.ics.videnyFilm;

import sk.upjs.ics.film.Film;
import sk.upjs.ics.pouzivatel.Pouzivatel;

import java.util.List;

public interface VidenyFilmDao {
    List<VidenyFilm> findVideneFilmyPouzivatela(long id);
    void pridatNovyVidenyFilm(VidenyFilm vf);
    Long vyberNajvacsieId();
}
