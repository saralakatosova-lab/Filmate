package sk.upjs.ics.spravaZoznamov;

import sk.upjs.ics.pouzivatel.Pouzivatel;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;

import java.util.List;

public interface SpravaZoznamovDao {
    //c
    void nastavSpravuZoznamu(ZoznamFilmov zf, List<Pouzivatel> pouzivatelia);
    void zdielajZoznam(Long zoznamId, Long pouzivatelId);
    //r
    List<SpravaZoznamov> findAllZobrazenePouzivatelom(Long id);
    List<SpravaZoznamov> findAllByPouzivatelId(Long id);
    SpravaZoznamov najdiZoznamNaSpravu(Long zoznamId, Long pouzivatelId);
    Long najdiVlastnikaZoznamu(Long zoznamId);
    //u
    void zobrazenieZoznamu(int zobrazenie, Long id);
    //d
    void vymazZoznamPouzivatelovi(Long spravaZoznamuId);
    void vymazZoznamVsetkymPouzivatelom(Long id);

}
