package sk.upjs.ics.security;

import javax.naming.AuthenticationException;

public interface AuthDao {
    AktualnyPouzivatel authenticate(String username, String password) throws AuthenticationException;
    AktualnyPouzivatel authenticateUsername(String username) throws AuthenticationException;


}
