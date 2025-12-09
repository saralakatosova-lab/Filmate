package sk.upjs.ics.film;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class StatistikaViewController {

    @FXML
    private Button databazaFilmovButton;

    @FXML
    private Button mojeZoznamyButton;

    @FXML
    private Button statistikaButton;

    @FXML
    private ListView<?> statistikaListView;

    @FXML
    private Button videneFilmyButton;

    @FXML
    void databazaFilmovActionButton(ActionEvent event) {
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/FilmyView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat FilmyView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        databazaFilmovButton.getScene().getWindow().hide();
        stage.setTitle("Filmy");

        stage.setScene(scene);

        stage.show();
    }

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

    @FXML
    void initialize(){
        statistikaButton.setDisable(true);
    }
}
