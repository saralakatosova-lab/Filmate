package sk.upjs.ics.spravaZoznamov;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import sk.upjs.ics.Factory;
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmovDao;

import java.util.HashMap;

import java.util.Map;


public class VyberZoznamuViewModel {
    private final Map<ZoznamFilmov, BooleanProperty> zobrazeneZoznamy = new HashMap<>();
    private final ZoznamFilmovDao zoznamFilmovDao = Factory.INSTANCE.getZoznamFilmovDao();
    private final SpravaZoznamovDao spravaZoznamovDao = Factory.INSTANCE.getSpravaZoznamovDao();

    public void nacitaj() {
        for (SpravaZoznamov sz : spravaZoznamovDao.findAllByPouzivatelId(Auth.INSTANCE.getAktualnyPouzivatel().getId())) {
            boolean zobrazeny = spravaZoznamovDao.findAllZobrazenePouzivatelom(Auth.INSTANCE.getAktualnyPouzivatel().getId()).contains(sz);
            zobrazeneZoznamy.put(zoznamFilmovDao.najdiPodlaId(sz.getZoznamId()), new SimpleBooleanProperty(zobrazeny));
        }
    }

    public BooleanProperty zobrazeneZoznamy(ZoznamFilmov zf) {
        return zobrazeneZoznamy.get(zf);
    }
}
