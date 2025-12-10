package sk.upjs.ics.videnyFilm;

import java.util.List;

public interface VidenyFilmDao {
    void pridatNovyVidenyFilm(VidenyFilm vf);

    List<VidenyFilm> findVideneFilmyPouzivatela(long id);
    VidenyFilm findById(Long idVidenyFilm);
   // Long vyberNajvacsieId();

    //update
    //void upravVidenyFilm(VidenyFilm videnyFilm);
}
