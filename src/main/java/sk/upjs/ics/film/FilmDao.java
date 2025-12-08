package sk.upjs.ics.film;

import java.util.List;

public interface FilmDao {
    List<Film> findAll();
    List<Film> najdiVsetkyZoZoznamu(Long zoznamId);

}
