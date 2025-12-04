package sk.upjs.ics.film;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import sk.upjs.ics.Factory;
import sk.upjs.ics.pouzivatel.PouzivatelDao;
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.videnyFilm.VidenyFilmDao;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmovDao;

public class FilmViewController {

    private final FilmDao filmDao = Factory.INSTANCE.getFilmDao();

    @FXML
    private Button databazaFilmovButton;

    @FXML
    private ListView<Film> databazaFilmovListView;

    @FXML
    private Button mojeZoznamyButton;

    @FXML
    private Button statistikaButton;

    @FXML
    private Button videneFilmyButton;

    @FXML
    void mojeZoznamyActionButton(ActionEvent event) {
        // otvori okno moje zoznamy
        // toto okno zavrie

    }

    @FXML
    void statistikaActionButton(ActionEvent event) {
        // otvori okno statistika, toto okno zavrie

    }

    @FXML
    void videneFilmyActionButton(ActionEvent event) {
        // otvori okno videnefilmyView, toto okno zavrie

    }

    @FXML
    void zoznamyListViewMouseClicked(MouseEvent event) {
        // po kliknuti na polozku zoznamu zobrazi okno filmyvzoznameView, toto okno zavrie
    }

    @FXML
    void initialize(){
        databazaFilmovButton.setDisable(true);
        //nacita do listView vsetky filmy, ktore su ulozene v tabulke filmy --- findAll
    }

}
