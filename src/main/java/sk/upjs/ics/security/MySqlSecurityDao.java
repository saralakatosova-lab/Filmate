package sk.upjs.ics.security;

import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.crypto.bcrypt.BCrypt;

import javax.naming.AuthenticationException;
import java.util.List;

public class MySqlSecurityDao implements AuthDao{

    private final JdbcOperations jdbcOperations;

    public MySqlSecurityDao(JdbcOperations jdbcOperations) {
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
            throw new IllegalStateException("Nasli sa viaceri uzivatelia s rovnakym username.");
        }

        if (users.isEmpty()){
            throw new AuthenticationException("Username neexistuje.");
        }

        var user = users.getFirst();
        boolean ok = BCrypt.checkpw(heslo, user.getHeslo());
        if (!ok){
            throw new AuthenticationException("Nespravne heslo.");
        }
        return user.getAktualnyPouzivatel();
    }
}
