package sk.upjs.ics.film;

import java.util.List;

public interface FilmDao {
    // create
    void vytvorFilm(Film film);
    // read
    List<Film> findAll();
    List<Film> najdiVsetkyZoZoznamu(Long zoznamId);
    Film najdiPodlaId(Long idFilmu);
    // update
   // void upravFilm(Film film);
    //delete

}
