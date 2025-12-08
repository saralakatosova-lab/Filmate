package sk.upjs.ics.security;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.crypto.bcrypt.BCrypt;

import javax.naming.AuthenticationException;
import java.util.List;

public class MySqlAuthDao implements AuthDao{

    private final JdbcOperations jdbcOperations;

    public MySqlAuthDao(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    private final String selectUserQuery = "SELECT id, username, heslo " + "FROM pouzivatel WHERE username = ?";

    private final RowMapper<AktualnyPouzivatelSHeslom> rowMapper = (rs, rowNum) ->{
        var user = new AktualnyPouzivatel();
        user.setId(rs.getLong("id"));
        user.setUsername(rs.getString("username"));

        var userWithPassword = new AktualnyPouzivatelSHeslom();
        userWithPassword.setAktualnyPouzivatel(user);
        userWithPassword.setHeslo(rs.getString("heslo"));
        return userWithPassword;
    };

    @Override
    public AktualnyPouzivatel authenticate(String username, String heslo) throws AuthenticationException {
        List<AktualnyPouzivatelSHeslom> users = jdbcOperations.query(selectUserQuery, rowMapper, username);
        if(users.size() >1){
            throw new IllegalStateException("Existuje viac pouzivatelov s danym username a heslom.");
        }

        if (users.isEmpty()){
            throw new AuthenticationException("Zadaný používateľ neexistuje.");
        }

        var user = users.getFirst();
        boolean ok = BCrypt.checkpw(heslo, user.getHeslo());
        if (!ok){
            throw new AuthenticationException("Nespravne heslo.");
        }
        return user.getAktualnyPouzivatel();
    }

    public AktualnyPouzivatel authenticateUsername(String username) throws AuthenticationException {
        List<AktualnyPouzivatelSHeslom> users = jdbcOperations.query("SELECT id, username, heslo " + "FROM pouzivatel where username = ?", rowMapper, username);
        if (!users.isEmpty()) {
            throw new AuthenticationException("Používateľ so zadaným username už existuje.");
        }
        return new AktualnyPouzivatel();
    }
}
