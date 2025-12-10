package sk.upjs.ics.pouzivatel;

import java.util.List;

public interface PouzivatelDao {
    //create, read, update, delete
    void vytvorPouzivatela(Long id, String username, String heslo);
    //READ
    Long vyberNajvacsieId();
    int ziskajTemuPouzivatela(Long id);
    int ziskajJazykPouzivatela(Long id);
    //Pouzivatel findById(long id);
    List<Pouzivatel> findAll();
}
