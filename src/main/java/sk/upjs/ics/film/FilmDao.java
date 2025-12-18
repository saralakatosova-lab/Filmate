package sk.upjs.ics.film;

import java.util.List;

public interface FilmDao {
    // create
    void vytvorFilm(Film film);
    // read
    List<Film> findAll();
    List<Film> najdiVsetkyZoZoznamu(Long zoznamId);
    Film najdiPodlaId(Long idFilmu);
    Film najdiPodlaNazvuARoku(String nazov, Integer rok);
    List<Film> najdiVsetkyFilmyUlozeneVZoznamochPouzivatela(Long pouzivatelId);

    List<Film> filtrujPodlaZanerId(Long zanerId);
    List<Film> filtrujPodlaKrajinaId(Long krajinaId);
    List<Film> filtrujPodlaRoku(Integer rok);


    // update
   // void upravFilm(Film film);
    //delete

}
