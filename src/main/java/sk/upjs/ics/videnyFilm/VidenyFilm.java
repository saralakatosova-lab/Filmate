package sk.upjs.ics.videnyFilm;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class VidenyFilm {
    private long id;
    private long pouzivatelId;
    private long filmId;
    private long zoznamFilmovId;
    private LocalDateTime casPozretia;
    private int hodnotenie; //obmedzenia na hodnoty <0,5>
    private String poznamky;
}
