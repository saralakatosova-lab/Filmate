package sk.upjs.ics.film;

import javafx.beans.property.Property;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class FilmModel {

    private final Property<ObservableList<Film>> filmy = new SimpleListProperty<>();

    public Property<ObservableList<Film>> zoznamyProperty(){
        return filmy;
    }

    public void setPage(List<Film> film) {
        if (filmy.getValue() == null) {
            filmy.setValue(FXCollections.observableArrayList());
        }
        filmy.getValue().clear();
        filmy.getValue().addAll(film);
    }
}
