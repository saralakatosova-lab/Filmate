package sk.upjs.ics.film;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import sk.upjs.ics.Factory;

import java.io.IOException;

public class FilmViewController {

    private final FilmDao filmDao = Factory.INSTANCE.getFilmDao();

    private final FilmModel filmModel = new FilmModel();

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
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/View.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat View.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();

        mojeZoznamyButton.getScene().getWindow().hide();
        stage.setTitle("Moje zoznamy");

        stage.setScene(scene);

        stage.show();
    }

    @FXML
    void statistikaActionButton(ActionEvent event) {
        //spusti okno statistikaView
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/StatistikaView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat StatistikaView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();

        statistikaButton.getScene().getWindow().hide();
        stage.setTitle("Štatistika");

        stage.setScene(scene);

        stage.show();
    }

    @FXML
    void videneFilmyActionButton(ActionEvent event) {
        // spusti okno videneFilmyView
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/videnyFilm/VideneFilmyView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat VideneFilmyView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        videneFilmyButton.getScene().getWindow().hide();
        stage.setTitle("Videné filmy");

        stage.setScene(scene);
        stage.show();
    }

    private void nacitajFilmy() {
        var zoznamFilmovPage = filmDao.findAll();
        filmModel.setPage(zoznamFilmovPage);
    }

    @FXML
    void initialize(){
        databazaFilmovButton.setDisable(true);

        databazaFilmovListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Film item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item.getNazov() + "     dĺžka filmu: " + item.getDlzkaFilmu() + "     rok vydania: " + item.getRokVydania());
                }
            }
        });

        databazaFilmovListView.itemsProperty().bindBidirectional(filmModel.zoznamyProperty());
        nacitajFilmy();
    }
}
