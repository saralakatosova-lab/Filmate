package sk.upjs.ics.videnyFilm;

import org.springframework.jdbc.core.JdbcOperations;

public class MySqlVidenyFilm implements VidenyFilmDao{
    private final JdbcOperations jdbcOperations;
    public MySqlVidenyFilm(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    @Override
    public boolean findByFilmId(long filmId) {
        return false;
    }
}
