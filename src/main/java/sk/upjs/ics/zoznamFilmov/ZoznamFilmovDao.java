package sk.upjs.ics.zoznamFilmov;

import sk.upjs.ics.film.Film;
import sk.upjs.ics.pouzivatel.Pouzivatel;

import java.util.List;

public interface ZoznamFilmovDao {
    List<ZoznamFilmov> findAllZobrazenePouzivatelom(Long id);
    List<ZoznamFilmov> findAllByPouzivatelId(Long id);
    ZoznamFilmov vytvorNovyZoznam(String nazov, String popis);
    void pridajZoznamuFilmy(ZoznamFilmov zf, List<Film> filmy);
    void nastavSpravuZoznamu(ZoznamFilmov zf, List<Pouzivatel> pouzivatelia);
    void vymazZoznam(Long id);
    void zobrazenieZoznamu(int zobrazenie, Long id);
}

