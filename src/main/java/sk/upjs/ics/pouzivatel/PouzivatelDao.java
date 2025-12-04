package sk.upjs.ics.pouzivatel;

import java.util.List;

public interface PouzivatelDao {
    //create, read, update, delete
    Pouzivatel vytvorPouzivatela(Long id, String username, String heslo);
    Pouzivatel findById(long id);
    List<Pouzivatel> findAll();
    Long vyberNajvacsieId();

}
