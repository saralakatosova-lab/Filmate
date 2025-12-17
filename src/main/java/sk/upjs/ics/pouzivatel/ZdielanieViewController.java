package sk.upjs.ics.pouzivatel;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.util.StringConverter;
import lombok.Setter;
import sk.upjs.ics.Factory;
import sk.upjs.ics.spravaZoznamov.SpravaZoznamovDao;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmovDao;

public class ZdielanieViewController {
    private final PouzivatelDao pouzivatelDao = Factory.INSTANCE.getPouzivatelDao();
    private final SpravaZoznamovDao spravaZoznamovDao = Factory.INSTANCE.getSpravaZoznamovDao();

    @Setter
    private ZoznamFilmov zoznam;

    @FXML
    private ComboBox<Pouzivatel> pouzivateliaComboBox;

    @FXML
    private Button ulozitButton;

    @FXML
    void ulozitActionButton(ActionEvent event) {
        if(pouzivateliaComboBox.getValue()== null){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Chyba");
            alert.setHeaderText("Nie je možné uložiť!");
            alert.setContentText("Pred uložením vyber používateľa, ktorému chceš zoznam zdieľať.");
            alert.show();
            return;
        }
        if(spravaZoznamovDao.najdiZoznamNaSpravu(zoznam.getId(), pouzivateliaComboBox.getValue().getId()) != null){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Chyba");
            alert.setHeaderText("Nie je možné uložiť!");
            alert.setContentText("S vybraným používateľom je zoznam už zdieľaný.");
            alert.show();
            return;
        }
        spravaZoznamovDao.zdielajZoznam(zoznam.getId(), pouzivateliaComboBox.getValue().getId());
        ulozitButton.getScene().getWindow().hide();
    }

    @FXML
    void initialize(){
        pouzivateliaComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Pouzivatel pouzivatel) {
                if (pouzivatel == null) {
                    return "";
                }

                return pouzivatel.getUsername();
            }
            @Override
            public Pouzivatel fromString(String string) {
                for (Pouzivatel pouzivatel : pouzivateliaComboBox.getItems()) {
                    if (pouzivatel.getUsername().equals(string)) {
                        return pouzivatel;
                    }
                }
                return null;
            }
        });

        var pouzivatelia = pouzivatelDao.findAll();
        pouzivateliaComboBox.getItems().addAll(pouzivatelia);
    }

}
