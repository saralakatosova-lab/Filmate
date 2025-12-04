package sk.upjs.ics.film;

import java.util.List;

public interface FilmDao {
    List<Film> findAll();
    //zobrazit zoznam filmov ktore su v tabulke filmy v zozname s ID zoznamu (ako parameter)
}
