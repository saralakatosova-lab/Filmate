package sk.upjs.ics.film;

import sk.upjs.ics.videnyFilm.VidenyFilm;

import java.time.Month;
import java.time.format.TextStyle;
import java.util.*;

public class StatistikaService {

    public Map<String, Integer> vytvorMapuZanrov(List<VidenyFilm> videneFilmyPouzivatela, Integer rok){
        Map<String, Integer> mapaZanrov = new HashMap<>();
        for (VidenyFilm vf: videneFilmyPouzivatela){
            if(vf.getDatumPozretia().getYear() == rok) {
                String zaner = vf.getFilm().getZaner().getNazov();
                if (mapaZanrov.containsKey(zaner)) {
                    mapaZanrov.put(zaner, mapaZanrov.get(zaner) + 1);
                } else {
                    mapaZanrov.put(zaner, 1);
                }
            }
        }
        return mapaZanrov;
    }

    public Map<String, Integer> vytvorMapuKrajin(List<VidenyFilm> videneFilmyPouzivatela, Integer rok){
        Map<String, Integer> mapaZanrov = new HashMap<>();
        for (VidenyFilm vf: videneFilmyPouzivatela){
            if(vf.getDatumPozretia().getYear() == rok) {
                String krajina = vf.getFilm().getKrajinaPovodu().getKrajina();
                if (mapaZanrov.containsKey(krajina)) {
                    mapaZanrov.put(krajina, mapaZanrov.get(krajina) + 1);
                } else {
                    mapaZanrov.put(krajina, 1);
                }
            }
        }
        return mapaZanrov;
    }

    public Map<String, Integer> vytvorMapuFilmov(List<VidenyFilm> videneFilmyPouzivatela, Integer rok) {
        Map<String, Integer> mapaFilmov = new LinkedHashMap<>();
        for (int i = 1; i < 13; i++) {
            mapaFilmov.put(Month.of(i).getDisplayName(TextStyle.SHORT, new Locale("sk")), 0);
        }
        for (VidenyFilm vf : videneFilmyPouzivatela) {
            if (vf.getDatumPozretia().getYear() == rok) {
                String mesiac = vf.getDatumPozretia().getMonth().getDisplayName(TextStyle.SHORT, new Locale("sk"));
                mapaFilmov.put(mesiac, mapaFilmov.get(mesiac) + 1);
            }
        }
        return mapaFilmov;
    }

    public Map<String, Integer> vytvorMapuMinut(List<VidenyFilm> videneFilmyPouzivatela, Integer rok) {
        Map<String, Integer> mapaFilmov = new LinkedHashMap<>();
        for (int i = 1; i < 13; i++) {
            mapaFilmov.put(Month.of(i).getDisplayName(TextStyle.SHORT, new Locale("sk")), 0);
        }
        for (VidenyFilm vf : videneFilmyPouzivatela) {
            if (vf.getDatumPozretia().getYear() == rok) {
                String mesiac = vf.getDatumPozretia().getMonth().getDisplayName(TextStyle.SHORT, new Locale("sk"));
                mapaFilmov.put(mesiac, mapaFilmov.get(mesiac) + vf.getFilm().getDlzkaFilmu().getHour()*60 + vf.getFilm().getDlzkaFilmu().getMinute());
            }
        }
        return mapaFilmov;
    }

    public int pocetFilmov(List<VidenyFilm> videneFilmyPouzivatela, Integer rok){
        var pocet = 0;
        for (VidenyFilm vf : videneFilmyPouzivatela) {
            if (vf.getDatumPozretia().getYear() == rok) {
                pocet++;
            }
        }
        return pocet;
    }

    public int pocetMinut(List<VidenyFilm> videneFilmyPouzivatela, Integer rok){
        var pocet = 0;
        for (VidenyFilm vf : videneFilmyPouzivatela) {
            if (vf.getDatumPozretia().getYear() == rok) {
                pocet+= vf.getFilm().getDlzkaFilmu().getHour()*60 + vf.getFilm().getDlzkaFilmu().getMinute();
            }
        }
        return pocet;
    }

    public int pocetVidenychFilmovZoZoznamov(List<Film> filmyZoZoznamov, List<VidenyFilm> videneFilmy){
        Set<Film> vfilmy = new HashSet<>();
        for(VidenyFilm vf : videneFilmy){
            vfilmy.add(vf.getFilm());
        }

        int pocet = 0;

        for (Film f: filmyZoZoznamov){
            if(vfilmy.contains(f)){
                pocet++;
            }
        }
        return pocet;
    }

    public int pocetNevidenychFilmovZoZoznamov(List<Film> filmyZoZoznamov, List<VidenyFilm> videneFilmy){
        Set<Film> vfilmy = new HashSet<>();
        for(VidenyFilm vf : videneFilmy){
            vfilmy.add(vf.getFilm());
        }

        int pocet = 0;

        for (Film f: filmyZoZoznamov){
            if(!vfilmy.contains(f)){
                pocet++;
            }
        }
        return pocet;
    }
}
