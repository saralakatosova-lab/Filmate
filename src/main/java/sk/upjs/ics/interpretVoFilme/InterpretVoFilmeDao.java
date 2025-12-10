package sk.upjs.ics.interpretVoFilme;

public interface InterpretVoFilmeDao {
    //create
    void vytvorInterpretaVoFilme(InterpretVoFilme interpretVoFilme);
    //read
    InterpretVoFilme najdiPodlaId(Long idInterpretaVoFilme);
    //update
    //delete
}
