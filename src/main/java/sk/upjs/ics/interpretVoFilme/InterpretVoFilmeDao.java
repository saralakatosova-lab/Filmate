package sk.upjs.ics.interpretVoFilme;

import java.util.List;

public interface InterpretVoFilmeDao {
    //create
    void vytvorInterpretaVoFilme(Long filmId, InterpretVoFilme interpretVoFilme);
    //read
    InterpretVoFilme najdiPodlaId(Long idInterpretaVoFilme);
    List<InterpretVoFilme> najdiInterpretovFilmu(Long filmId);
    //update
    //delete
}
