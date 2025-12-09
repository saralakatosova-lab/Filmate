package sk.upjs.ics.film;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import sk.upjs.ics.videnyFilm.PridanieVidenehoFilmuViewController;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;

import java.io.IOException;

public class FilmyVZoznameViewController {

    private final FilmyVZoznameModel model = new FilmyVZoznameModel();

    @FXML
    private VBox filmyVBox;

    @FXML
    private Label nazovZoznamuLabel;

    @FXML
    private Label popisLabel;

    @FXML
    private Button spatButton;

    @FXML
    private Button zdielatZoznamButton;

    @FXML
    private ComboBox<Film> filmComboBox;

    @FXML
    private Button pridatNovyFilmButton;

    @FXML
    void PridatNovyFilmActionButton(ActionEvent event) {
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/NovyFilmView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat NovyFilmView.fxml", e);
        }
        var controller = (NovyFilmViewController) loader.getController();

        var scene = new Scene(pane);
        var stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Pridanie noveho filmu");

        stage.setScene(scene);

        stage.showAndWait();

        if(controller.isJeUlozene()){
            nacitaj(model.getZf());
        }

    }

    @FXML
    void onFilmComboBox(ActionEvent event){
//        var film = filmComboBox.getValue();
//        model.getZf().getZoznamFilmov().add(film);
//        nacitaj(model.getZf());
    }

    @FXML
    void spatActionButton(ActionEvent event) {
        spatButton.getScene().getWindow().hide();
    }

    @FXML
    void zdielatZoznamActionButton(ActionEvent event) {
        //otvori okno ZdielanieView toto okno zablokuje
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/pouzivatel/ZdielanieView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat ZdielanieView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);

        stage.setTitle("Zdieľanie zoznamu");

        stage.setScene(scene);

        stage.showAndWait();
    }

    public void nacitaj(ZoznamFilmov aktualnyZoznamFilmov) {
        this.model.nacitaj(aktualnyZoznamFilmov);

        nazovZoznamuLabel.setText(aktualnyZoznamFilmov.getNazov());
        popisLabel.setText(aktualnyZoznamFilmov.getPopis());
        for (var film : aktualnyZoznamFilmov.getZoznamFilmov()) {
            var checkBox = new CheckBox(film.getNazov() + "     dĺžka filmu: " + film.getDlzkaFilmu() + "     rok vydania: " + film.getRokVydania());
            var property = model.videnyFilm(film);
            checkBox.selectedProperty().bindBidirectional(property);
            if(property.get()){
                checkBox.setDisable(true);
            }

            checkBox.selectedProperty().addListener((obs, oldVal, newVal) -> {
                if (newVal && !oldVal) {
                    boolean ulozene = pridajFilmAkoVideny(film);

                    if (ulozene) {
                        property.set(true);
                        checkBox.setDisable(true);
                    } else {
                        property.set(false);
                    }
                }
            });

            filmyVBox.getChildren().add(checkBox);
        }
    }

    public boolean pridajFilmAkoVideny(Film film){
        try {
            var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/videnyFilm/PridanieVidenehoFilmuView.fxml"));

            Parent pane = loader.load();

            var controller = (PridanieVidenehoFilmuViewController) loader.getController();
            controller.setFilm(film);

            var scene = new Scene(pane);
            var stage = new Stage();

            // this will disable the main window while the "Log in" window is open
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Pridanie videneho filmu");

            stage.setScene(scene);

            stage.showAndWait();
            return controller.isJeUlozene();

        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat PridanieVidenehoFilmuView.fxml", e);
        }
    }
}

