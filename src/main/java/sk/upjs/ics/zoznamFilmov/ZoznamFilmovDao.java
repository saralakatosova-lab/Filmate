package sk.upjs.ics.zoznamFilmov;

import sk.upjs.ics.film.Film;
import sk.upjs.ics.pouzivatel.Pouzivatel;

import java.util.List;

public interface ZoznamFilmovDao {
    //create
    ZoznamFilmov vytvorNovyZoznam(String nazov, String popis);
    void pridajZoznamuFilmy(ZoznamFilmov zf, List<Film> filmy);

    //read
    ZoznamFilmov najdiPodlaId(Long idZoznamu);
    //delete

}

