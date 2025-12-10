package sk.upjs.ics.security;

import lombok.Data;
import sk.upjs.ics.videnyFilm.VidenyFilm;

import java.util.List;

@Data
public class AktualnyPouzivatel {
    private Long id;
    private String username;
    private int tema;
    private int jazyk;
}
