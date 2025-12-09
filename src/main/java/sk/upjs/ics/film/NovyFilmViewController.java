package sk.upjs.ics.film;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lombok.Getter;

import java.io.IOException;

public class NovyFilmViewController {

    @Getter
    private boolean jeUlozene = false;

    @FXML
    private TextField dlzkaFilmuTextView;

    @FXML
    private ComboBox<?> herciComboBox;

    @FXML
    private ComboBox<?> hudbaComboBox;

    @FXML
    private ChoiceBox<?> krajinaChoiceBox;

    @FXML
    private TextField nazovFilmuTextField;

    @FXML
    private Button pridatHercaButton;

    @FXML
    private Button pridatHudbuButton;

    @FXML
    private Button pridatReziseraButton;

    @FXML
    private ComboBox<?> reziser;

    @FXML
    private TextField rokVydaniaTextField;

    @FXML
    private Button ulozitButton;

    @FXML
    private ComboBox<?> zanerComboBox;

    @FXML
    void herciComboBoxAction(ActionEvent event) {

    }

    @FXML
    void hudbaComboBoxAction(ActionEvent event) {

    }

    @FXML
    void pridatHercaActionButton(ActionEvent event) {
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/InterpretView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat InterpretView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();

        stage.initModality(Modality.APPLICATION_MODAL);

        stage.setTitle("Herec");

        stage.setScene(scene);

        stage.showAndWait();
    }

    @FXML
    void pridatHudbuActionButton(ActionEvent event) {
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/InterpretView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat InterpretView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();

        stage.initModality(Modality.APPLICATION_MODAL);

        stage.setTitle("Hudba");

        stage.setScene(scene);

        stage.showAndWait();
    }

    @FXML
    void pridatReziseraActionButton(ActionEvent event) {
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/InterpretView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat InterpretView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();

        stage.initModality(Modality.APPLICATION_MODAL);

        stage.setTitle("Reziser");

        stage.setScene(scene);

        stage.showAndWait();
    }

    @FXML
    void reziserComboBoxAction(ActionEvent event) {

    }

    @FXML
    void ulozitActionButton(ActionEvent event) {
        jeUlozene=true;
        ulozitButton.getScene().getWindow().hide();
    }

    @FXML
    void zanerComboBoxAction(ActionEvent event) {

    }

}
