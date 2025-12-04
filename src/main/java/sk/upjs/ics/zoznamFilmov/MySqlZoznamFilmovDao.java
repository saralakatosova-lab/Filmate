package sk.upjs.ics.zoznamFilmov;

import org.springframework.jdbc.core.JdbcOperations;

import java.util.List;

public class MySqlZoznamFilmovDao implements ZoznamFilmovDao{
    private final JdbcOperations jdbcOperations;
    public MySqlZoznamFilmovDao(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    @Override
    public List<ZoznamFilmov> findAll() {
        return List.of();
    }
}
