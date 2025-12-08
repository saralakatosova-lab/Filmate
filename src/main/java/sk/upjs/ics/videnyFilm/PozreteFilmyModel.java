package sk.upjs.ics.videnyFilm;

import javafx.beans.property.Property;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import sk.upjs.ics.Factory;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmovDao;

import java.util.List;

public class PozreteFilmyModel {
    private final VidenyFilmDao videnyFilmDao = Factory.INSTANCE.getVidenyFilmDao();


    private final Property<ObservableList<VidenyFilm>> videneFilmy = new SimpleListProperty<>();

    public Property<ObservableList<VidenyFilm>> zoznamyProperty(){
        return videneFilmy;
    }

    public void setPage(List<VidenyFilm> vFilmy) {
        if (videneFilmy.getValue() == null) {
            videneFilmy.setValue(FXCollections.observableArrayList());
        }
        videneFilmy.getValue().clear();
        videneFilmy.getValue().addAll(vFilmy);
    }
}
