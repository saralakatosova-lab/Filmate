package sk.upjs.ics.film;

import org.springframework.jdbc.core.JdbcOperations;

import java.util.List;

public class MySqlFilmDao implements FilmDao{
    private final JdbcOperations jdbcOperations;
    public MySqlFilmDao(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    @Override
    public List<Film> findAll() {
        return List.of();
    }
}
