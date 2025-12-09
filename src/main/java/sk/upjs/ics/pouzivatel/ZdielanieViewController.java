package sk.upjs.ics.pouzivatel;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;

public class ZdielanieViewController {

    @FXML
    private ComboBox<?> pouzivateliaComboBox;

    @FXML
    private Button ulozitButton;

    @FXML
    void pouzivateliaComboBoxAction(ActionEvent event) {

    }

    @FXML
    void ulozitActionButton(ActionEvent event) {
        //ulozenie
        ulozitButton.getScene().getWindow().hide();
    }

}
