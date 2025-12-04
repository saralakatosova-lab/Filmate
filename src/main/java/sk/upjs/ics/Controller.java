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
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmovDao;
import sk.upjs.ics.zoznamFilmov.ZoznamyModel;

import java.io.IOException;

public class Controller {

    private final ZoznamFilmovDao zoznamFilmovDao = Factory.INSTANCE.getZoznamFilmovDao();

    private ZoznamyModel zoznamyModel = new ZoznamyModel();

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
    }

    @FXML
    void statistikaActionButton(ActionEvent event) {
        //spusti okno statistikaView
    }

    @FXML
    void videneFilmyActionButton(ActionEvent event) {
        // spusti okno videneFilmyView
    }

    @FXML
    void pridatZoznamActionButton(ActionEvent event) {
        // nacita okno vyberZoznamuView
        // po navrate spat aktualizuje nacitane zoznamy
    }

    @FXML
    void vytvoritZoznamActionButton(ActionEvent event) {
        // nacita okno vytvorit zoznam
        // po navrate spat aktualizuje nacitane zoznamy
    }

    @FXML
    void zoznamyListViewMouseClicked(MouseEvent event) {
        // nacita okno filmyVZoznameView
        // !!!!!!! ako si preniest id zoznamu??????
    }

    private void nacitajZoznamy() {
        var zoznamFilmovPage = zoznamFilmovDao.findAll();
        zoznamyModel.setPage(zoznamFilmovPage);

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

        // this will disable the main window while the "Log in" window is open
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Log in");

        stage.setScene(scene);

        stage.showAndWait();
    }

    @FXML
    void initialize(){
        zoznamyListView.setCellFactory(param -> new ListCell<>(){
            @Override
            protected void updateItem(ZoznamFilmov item, boolean empty){
                super.updateItem(item,empty);
                if(empty || item == null){
                    setText(null);
                    setGraphic(null);
                }else {
                    setText(item.getNazov()+"\n"+item.getPopis()); // nestaci zobrazit len nazov??
                }
            }
        });

        zoznamyListView.itemsProperty().bindBidirectional(zoznamyModel.zoznamyProperty());
        nacitajZoznamy();

        mojeZoznamyButton.setDisable(true);

        openLoginDialog();
        if (Auth.INSTANCE.getAktualnyPouzivatel() == null) {
            System.exit(0);
        }
    }

}
// vychodenie vynimky ak je pouzite rovnake username zmenit miesto vypisu