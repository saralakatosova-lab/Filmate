package sk.upjs.ics.interpret;

import java.util.List;

public interface InterpretDao {
    void vytvorInterpreta(Interpret interpret);

    List<Interpret> findAll();
    Interpret findById(Long idInterpreta);
    Interpret najdiInterpreta(String meno, String priezvisko);
}
