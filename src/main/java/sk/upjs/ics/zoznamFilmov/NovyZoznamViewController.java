package sk.upjs.ics.zoznamFilmov;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import sk.upjs.ics.Factory;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.pouzivatel.Pouzivatel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class NovyZoznamViewController {
    private final ZoznamFilmovDao zoznamFilmovDao = Factory.INSTANCE.getZoznamFilmovDao();
    private final List<Film> filmy = new ArrayList<>();
    private final List<Pouzivatel> pouzivatelia = new ArrayList<>();

    @FXML
    private ChoiceBox<Film> filmyComboBox;

    @FXML
    private TextField nazovTextField;

    @FXML
    private TextArea popisTextField;

    @FXML
    private ChoiceBox<Pouzivatel> pouzivateliaComboBox;

    @FXML
    private Button pridanieNovehoFilmuButton;

    @FXML
    private Button ulozitButton;

    @FXML
    void pridanieNovehoFilmuActionButton(ActionEvent event) {
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/NovyFilmView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat NovyFilmView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Pridanie noveho filmu");

        stage.setScene(scene);

        stage.showAndWait();
    }

    @FXML
    void ulozitActionButton(ActionEvent event) {
        if(nazovTextField.getText() == null || nazovTextField.getText().isBlank()
        || popisTextField.getText() == null || popisTextField.getText().isBlank()
        || filmy.isEmpty() || pouzivatelia.isEmpty() ){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Chyba");
            alert.setHeaderText("Nie je možné uložiť!");
            alert.setContentText("Vyplň všetky polia.");
            alert.show();
            return;
        }
        ZoznamFilmov zf = zoznamFilmovDao.vytvorNovyZoznam(nazovTextField.getText(), popisTextField.getText());
        //ziskat filmy
        zoznamFilmovDao.pridajZoznamuFilmy(zf, filmy);
        //ziskat pouzivatelov
        zoznamFilmovDao.nastavSpravuZoznamu(zf,pouzivatelia);

        //ulozit
        ulozitButton.getScene().getWindow().hide();
    }

//    private void obnovVBox() {
//        zoznamVBox.getChildren().clear();
//
//        for (Film film : docasnePridavaneFilmy) {
//            HBox riadok = new HBox(10);
//
//            Label lbl = new Label(film.getNazov());
//
//            Button xButton = new Button("X");
//            xButton.setOnAction(e -> {
//                docasnePridavaneFilmy.remove(film);
//                obnovVBox();
//            });
//
//            riadok.getChildren().addAll(lbl, xButton);
//            zoznamVBox.getChildren().add(riadok);
//        }
//    }
}
