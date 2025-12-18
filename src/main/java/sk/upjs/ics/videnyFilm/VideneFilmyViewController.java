package sk.upjs.ics.videnyFilm;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import sk.upjs.ics.Factory;
import sk.upjs.ics.LanguageLoader;
import sk.upjs.ics.StyleLoader;
import sk.upjs.ics.film.FilmyVZoznameViewController;
import sk.upjs.ics.security.Auth;

import java.io.IOException;

public class VideneFilmyViewController {

    private final VidenyFilmDao videnyFilmDao = Factory.INSTANCE.getVidenyFilmDao();

    private final PozreteFilmyModel pozreteFilmyModel = new PozreteFilmyModel();

    @FXML
    private Label hlaskaLabel;

    @FXML
    private Button databazaFilmovButton;

    @FXML
    private Button mojeZoznamyButton;

    @FXML
    private ListView<VidenyFilm> pozreteFilmyListView;

    @FXML
    private Button statistikaButton;

    @FXML
    private Button videneFilmyButton;

    @FXML
    void databazaFilmovActionButton(ActionEvent event) {
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/FilmyView.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat FilmyView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);

        databazaFilmovButton.getScene().getWindow().hide();
        stage.setTitle("Filmy");

        stage.setScene(scene);

        stage.show();
    }

    @FXML
    void mojeZoznamyActionButton(ActionEvent event) {
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/View.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat View.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);

        mojeZoznamyButton.getScene().getWindow().hide();
        stage.setTitle("Moje zoznamy");

        stage.setScene(scene);

        stage.show();
    }

    @FXML
    void statistikaActionButton(ActionEvent event) {
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/StatistikaView.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat StatistikaView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);

        statistikaButton.getScene().getWindow().hide();
        stage.setTitle("Štatistika");

        stage.setScene(scene);

        stage.show();
    }

    @FXML
    void onVideneFilmyClicked(MouseEvent event){
        if (event.getClickCount() == 2) {
            var videnyFilm = pozreteFilmyListView.getSelectionModel().getSelectedItem();
            nacitajVidenyFilm(videnyFilm);
        }
    }

    private void nacitajVidenyFilm(VidenyFilm videnyFilm){
        // nacita okno filmyVZoznameView
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/videnyFilm/infoOVidenomFilmeView.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat infoOVidenomFilmeView.fxml", e);
        }

        var controller = (InfoOVidenomFilmeController) loader.getController();

        controller.nacitaj(videnyFilm);

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);

        stage.initModality(Modality.APPLICATION_MODAL);

        stage.setTitle("Videny film");

        stage.setScene(scene);

        stage.showAndWait();
    }

    private void nacitajFilmy() {
        var zoznamFilmovPage = videnyFilmDao.findVideneFilmyPouzivatela(Auth.INSTANCE.getAktualnyPouzivatel().getId());
        if (zoznamFilmovPage == null || zoznamFilmovPage.isEmpty()){
            hlaskaLabel.setVisible(true);
            pozreteFilmyListView.setVisible(false);
        }else{
            hlaskaLabel.setVisible(false);
            hlaskaLabel.setMaxHeight(0);
            pozreteFilmyListView.setVisible(true);
            pozreteFilmyModel.setPage(zoznamFilmovPage);
        }
    }

    @FXML
    void initialize() {
        videneFilmyButton.setDisable(true);

        pozreteFilmyListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(VidenyFilm item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item.getFilm().getNazov() + "   (" + item.getFilm().getRokVydania() + ")   |   " + item.getDatumPozretia().getDayOfMonth() + ". " +
                            item.getDatumPozretia().getMonthValue() + ". " + item.getDatumPozretia().getYear() +
                            "   |   hodnotenie: " + item.getHodnotenie());
                }
            }
        });

        pozreteFilmyListView.itemsProperty().bindBidirectional(pozreteFilmyModel.zoznamyProperty());
        nacitajFilmy();
    }
}
