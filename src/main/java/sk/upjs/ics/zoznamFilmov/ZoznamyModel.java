package sk.upjs.ics.zoznamFilmov;

import javafx.beans.property.Property;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import sk.upjs.ics.Factory;

import java.util.List;

public class ZoznamyModel {
    private final ZoznamFilmovDao zoznamFilmovDao = Factory.INSTANCE.getZoznamFilmovDao();


    private final Property<ObservableList<ZoznamFilmov>> zoznamy = new SimpleListProperty<>();

    public Property<ObservableList<ZoznamFilmov>> zoznamyProperty(){
        return zoznamy;
    }

    public void setPage(List<ZoznamFilmov> zoznamyFilmov) {
        if (zoznamy.getValue() == null) {
            zoznamy.setValue(FXCollections.observableArrayList());
        }
        zoznamy.getValue().clear();
        zoznamy.getValue().addAll(zoznamyFilmov);
    }
}
