package sk.upjs.ics.pouzivatel;

import java.util.List;

public interface PouzivatelDao {
    //create, read, update, delete
    void vytvorPouzivatela(Long id, String username, String heslo);
    //READ
    Long vyberNajvacsieId();
    Pouzivatel findById(long id);
    List<Pouzivatel> findAll();
}
