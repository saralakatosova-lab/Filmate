package sk.upjs.ics.zoznamFilmov;

import java.util.List;

public interface ZoznamFilmovDao {
    List<ZoznamFilmov> findAllById(Long id);
}

