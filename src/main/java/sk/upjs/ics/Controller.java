package sk.upjs.ics;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import sk.upjs.ics.film.FilmDao;
import sk.upjs.ics.film.FilmyVZoznameViewController;
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.spravaZoznamov.SpravaZoznamovDao;
import sk.upjs.ics.videnyFilm.VidenyFilmDao;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmovDao;
import sk.upjs.ics.zoznamFilmov.ZoznamyModel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Controller {

    private final ZoznamFilmovDao zoznamFilmovDao = Factory.INSTANCE.getZoznamFilmovDao();
    private final SpravaZoznamovDao spravaZoznamovDao = Factory.INSTANCE.getSpravaZoznamovDao();

    private final FilmDao filmDao = Factory.INSTANCE.getFilmDao();


    private final ZoznamyModel zoznamyModel = new ZoznamyModel();

    @FXML
    private Button databazaFilmovButton;

    @FXML
    private Button mojeZoznamyButton;

    @FXML
    private Button pridatZoznamButton;

    @FXML
    private Button statistikaButton;

    @FXML
    private Button videneFilmyButton;

    @FXML
    private Button vytvoritZoznamButton;

    @FXML
    private ListView<ZoznamFilmov> zoznamyListView;

    @FXML
    void databazaFilmovActionButton(ActionEvent event) {
        // spusti okno FilmyView
        var loader = new FXMLLoader(getClass().getResource("film/FilmyView.fxml"));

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
    void statistikaActionButton(ActionEvent event) {
        //spusti okno statistikaView
        var loader = new FXMLLoader(getClass().getResource("film/StatistikaView.fxml"));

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
        var loader = new FXMLLoader(getClass().getResource("videnyFilm/VideneFilmyView.fxml"));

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
    void pridatZoznamActionButton(ActionEvent event) {
        // nacita okno vyberZoznamuView
        // po navrate spat aktualizuje nacitane zoznamy
        var loader = new FXMLLoader(getClass().getResource("zoznamFilmov/VyberZoznamuView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat VyberZoznamovView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);

        stage.setTitle("Výber ďalšieho zoznamu");

        stage.setScene(scene);

        stage.showAndWait();

        nacitajZoznamy();
    }

    @FXML
    void vytvoritZoznamActionButton(ActionEvent event) {
        // nacita okno vytvorit zoznam
        // po navrate spat aktualizuje nacitane zoznamy
        var loader = new FXMLLoader(getClass().getResource("zoznamFilmov/NovyZoznamView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat NovyZoznamView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);


        stage.setTitle("Vytvor nový zoznam");

        stage.setScene(scene);

        stage.showAndWait();

        nacitajZoznamy();
    }

    @FXML
    void zoznamyListViewMouseClicked(MouseEvent event) {
        if (event.getClickCount() == 2) {
            var aktualnyZoznam = zoznamyListView.getSelectionModel().getSelectedItem();

            aktualnyZoznam.setZoznamFilmov(filmDao.najdiVsetkyZoZoznamu(aktualnyZoznam.getId()));
            nacitajFilmyVZozname(aktualnyZoznam);
        }
    }


    private void nacitajFilmyVZozname(ZoznamFilmov aktualnyZoznamFilmov){
        // nacita okno filmyVZoznameView
        var loader = new FXMLLoader(getClass().getResource("film/FilmyVZoznameView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat FilmyVZoznameView.fxml", e);
        }

        var controller = (FilmyVZoznameViewController) loader.getController();

        controller.nacitaj(aktualnyZoznamFilmov);

        var scene = new Scene(pane);
        var stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);

        stage.setTitle("Zoznam Filmov");

        stage.setScene(scene);

        stage.showAndWait();
    }

    private void nacitajZoznamy() {
        var spravaZoznamu = spravaZoznamovDao.findAllZobrazenePouzivatelom(Auth.INSTANCE.getAktualnyPouzivatel().getId());
        List<ZoznamFilmov> zoznamy = new ArrayList<>();
        for (var sz: spravaZoznamu){
            zoznamy.add(zoznamFilmovDao.najdiPodlaId(sz.getZoznamId()));
        }
        zoznamyModel.setPage(zoznamy);
    }

    private void openLoginDialog() {
        var loader = new FXMLLoader(getClass().getResource("security/LoginView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat LoginView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        //nacitajTemu(scene);

        // this will disable the main window while the "Log in" window is open
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Prihlásenie");

        stage.setScene(scene);

        stage.showAndWait();
    }

    @FXML
    void initialize(){
        if(Auth.INSTANCE.getAktualnyPouzivatel() == null){
            openLoginDialog();
        }

        if (Auth.INSTANCE.getAktualnyPouzivatel() == null) {
            System.exit(0);
        }

        zoznamyListView.setCellFactory(param -> new ListCell<>(){
            @Override
            protected void updateItem(ZoznamFilmov item, boolean empty){
                super.updateItem(item,empty);
                if(empty || item == null){
                    setText(null);
                    setGraphic(null);
                }else {
                    setText(item.getNazov()+"\n"+item.getPopis());
                }
            }
        });

        zoznamyListView.itemsProperty().bindBidirectional(zoznamyModel.zoznamyProperty());
        nacitajZoznamy();
        mojeZoznamyButton.setDisable(true);
    }

//    private void nacitajTemu(Scene scena){
//        scena.getStylesheets().clear();
//        if (Auth.INSTANCE.getAktualnyPouzivatel().getTema() == 0){
//            scena.getStylesheets().add("css");
//        }else{
//            scena.getStylesheets().add("css");
//        }
//    }
//
//    private void nacitajJazyk(Scene scena){
//        scena.getStylesheets().clear();
//        if (Auth.INSTANCE.getAktualnyPouzivatel().getJazyk() == 0){
//            scena.getStylesheets().add(".css");
//        }else{
//            scena.getStylesheets().add(".css");
//        }
//    }


}