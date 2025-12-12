package sk.upjs.ics.film;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import lombok.Getter;
import sk.upjs.ics.Factory;
import sk.upjs.ics.interpret.Interpret;
import sk.upjs.ics.interpret.InterpretDao;

public class InterpretViewController {

    private final InterpretDao interpretDao = Factory.INSTANCE.getInterpretDao();
    @Getter
    private Interpret interpret;
    @FXML
    private TextField menoTextField;

    @FXML
    private TextField priezviskoTextField;

    @FXML
    private Button ulozitButton;

    @FXML
    void ulozitActionButton(ActionEvent event) {
        if (menoTextField.getText() == null || menoTextField.getText().isBlank()
                || priezviskoTextField.getText() == null || priezviskoTextField.getText().isBlank()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Chyba");
            alert.setHeaderText("Nie je možné uložiť!");
            alert.setContentText("Vyplň všetky povinne polia.");
            alert.showAndWait();
            return;
        }
        Interpret interpret = new Interpret();
        interpret.setMeno(menoTextField.getText());
        interpret.setPriezvisko(priezviskoTextField.getText());
        interpretDao.vytvorInterpreta(interpret);
        this.interpret = interpret;
        ulozitButton.getScene().getWindow().hide();
    }

}
