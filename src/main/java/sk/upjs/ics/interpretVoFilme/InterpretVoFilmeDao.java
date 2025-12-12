package sk.upjs.ics.interpretVoFilme;

import sk.upjs.ics.interpret.Interpret;

import java.util.List;

public interface InterpretVoFilmeDao {
    //create
    void vytvorInterpretaVoFilme(Long filmId, List<Interpret> interpreti, Rola rola);
    //read
    InterpretVoFilme najdiPodlaId(Long idInterpretaVoFilme);
    List<InterpretVoFilme> najdiInterpretovFilmu(Long filmId);
    //update
    //delete
}
