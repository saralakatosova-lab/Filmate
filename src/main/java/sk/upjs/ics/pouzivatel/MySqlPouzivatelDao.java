package sk.upjs.ics.pouzivatel;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.ResultSetExtractor;
import sk.upjs.ics.exceptions.NotFoundException;
import sk.upjs.ics.security.Auth;

import java.util.ArrayList;
import java.util.List;

public class MySqlPouzivatelDao implements PouzivatelDao {
    private final JdbcOperations jdbcOperations;
    public MySqlPouzivatelDao(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    private final ResultSetExtractor<List<Pouzivatel>> resultSetExtractor = rs -> {
        var pouzivatelia = new ArrayList<Pouzivatel>();
        while (rs.next()) {
            var pouzivatel = Pouzivatel.fromResultSet(rs);
            pouzivatelia.add(pouzivatel);
        }
        return pouzivatelia;
    };

    private final String selectPouzivatelQuery = "SELECT id, username FROM pouzivatel";

    @Override
    public void vytvorPouzivatela(Long id, String username, String heslo) {
        jdbcOperations.update(
                "INSERT INTO pouzivatel(id, username, heslo, jazyk, motiv) VALUES (?, ?, ?, ?, ?)",
                id,
                username,
                heslo,
                0,
                0
        );
    }

    @Override
    public Long vyberNajvacsieId() {
        return jdbcOperations.queryForObject("SELECT MAX(id) FROM pouzivatel WHERE id > 0", Long.class);
    }

    @Override
    public int ziskajTemuPouzivatela(Long id) {
        return jdbcOperations.queryForObject("SELECT motiv FROM pouzivatel" + " WHERE id = ?", Integer.class, id);
    }

    @Override
    public int ziskajJazykPouzivatela(Long id) {
        return jdbcOperations.queryForObject("SELECT jazyk FROM pouzivatel" + " WHERE id = ?", Integer.class, id);
    }

    @Override
    public Pouzivatel findById(long id) {
        var pouzivatel = jdbcOperations.query(selectPouzivatelQuery + " WHERE id = ?", resultSetExtractor, id);
        if (pouzivatel == null || pouzivatel.isEmpty()) {
            throw new NotFoundException("User with id " + id + " not found.");
        }
        return pouzivatel.getFirst();
    }

    @Override
    public List<Pouzivatel> findAll() {
        return jdbcOperations.query(selectPouzivatelQuery + " WHERE id != ?" + " ORDER BY username", resultSetExtractor, Auth.INSTANCE.getAktualnyPouzivatel().getId());
    }
}
