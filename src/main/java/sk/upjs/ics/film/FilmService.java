package sk.upjs.ics.film;

import lombok.Getter;
import lombok.Setter;
import sk.upjs.ics.Factory;
import sk.upjs.ics.interpret.InterpretDao;
import sk.upjs.ics.interpretVoFilme.InterpretVoFilme;
import sk.upjs.ics.interpretVoFilme.InterpretVoFilmeDao;
import sk.upjs.ics.krajina.Krajina;
import sk.upjs.ics.zaner.Zaner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FilmService {

    private final FilmDao filmDao = Factory.INSTANCE.getFilmDao();
    private final InterpretVoFilmeDao interpretVoFilmeDao = Factory.INSTANCE.getInterpretVoFilmeDao();

    @Getter @Setter
    private Object filter;

    public List<Integer> najdiRoky(){
        List<Integer> roky = new ArrayList<>();
        for (Film f : filmDao.findAll()) {
            var rok = f.getRokVydania();
            if (!roky.contains(rok)) {
                roky.add(rok);
            }
        }
        Collections.sort(roky);
        return roky;
    }

    public List<Krajina> najdiKrajiny(){
        List<Krajina> krajiny = new ArrayList<>();
        for (Film f : filmDao.findAll()) {
            var krajina = f.getKrajinaPovodu();
            if (!krajiny.contains(krajina)) {
                krajiny.add(krajina);
            }
        }
        return krajiny;
    }

    public List<Zaner> najdiZanre(){
        List<Zaner> zanre = new ArrayList<>();
        for (Film f : filmDao.findAll()) {
            var zaner = f.getZaner();
            if (!zanre.contains(zaner)) {
                zanre.add(zaner);
            }
        }
        return zanre;
    }

    public List<Film> najdiFilmySInterpretom(List<InterpretVoFilme> interpretiVoFilme){
        List<Film> filmy = new ArrayList<>();
        for(Film f: filmDao.findAll()) {
            for (InterpretVoFilme i : interpretVoFilmeDao.najdiInterpretovFilmu(f.getId())) {
                if(interpretiVoFilme.contains(i)){
                    filmy.add(f);
                    break;
                }
            }
        }
        return filmy;
    }

}
