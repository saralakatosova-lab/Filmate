package sk.upjs.ics.videnyFilm;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import lombok.Getter;
import lombok.Setter;
import sk.upjs.ics.Factory;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.security.Auth;


import java.time.LocalDateTime;

public class PridanieVidenehoFilmuViewController {

    @Setter
    private Film film;
    @Getter
    private boolean jeUlozene = false;

    private CheckBox[] checkBoxes;

    private final VidenyFilmDao videnyFilmDao = Factory.INSTANCE.getVidenyFilmDao();

    @FXML
    private CheckBox Hodnotenie1;

    @FXML
    private CheckBox Hodnotenie2;

    @FXML
    private CheckBox Hodnotenie3;

    @FXML
    private CheckBox Hodnotenie4;

    @FXML
    private CheckBox Hodnotenie5;

    @FXML
    private DatePicker datumPozretiaDatePicker;

    @FXML
    private TextArea poznamkyTextArea;

    @FXML
    private Button ulozitButton;

    @FXML
    void ulozitActionButton(ActionEvent event) {
        VidenyFilm vf = new VidenyFilm();
        var najvacsieId = videnyFilmDao.vyberNajvacsieId();
        if(najvacsieId!=null){
            vf.setId(najvacsieId+1);
        } else{
            vf.setId(1L);
        }

        vf.setFilm(film);
        vf.setHodnotenie(ziskajHodnotenie());
        vf.setPoznamky(poznamkyTextArea.getText());
        vf.setCasPozretia(LocalDateTime.now());


        //pridat do databazy
        videnyFilmDao.pridatNovyVidenyFilm(vf);

        jeUlozene = true;
        ulozitButton.getScene().getWindow().hide();
    }

    @FXML
    void initialize(){
        checkBoxes = new CheckBox[]{Hodnotenie1,Hodnotenie2,Hodnotenie3,Hodnotenie4,Hodnotenie5};

        for (int i = 0; i < checkBoxes.length; i++) {
            int index = i;
            checkBoxes[i].setOnAction(e -> nacitajHodnotenie(index));
        }
    }

    private void nacitajHodnotenie(int idx){
        for (int i = 0; i <= idx; i++) {
            checkBoxes[i].setSelected(true);
        }

        for (int i = idx + 1; i < checkBoxes.length; i++) {
            checkBoxes[i].setSelected(false);
        }
    }

    private int ziskajHodnotenie() {
        for (int i = checkBoxes.length - 1; i >= 0; i--) {
            if (checkBoxes[i].isSelected()) {
                return i + 1;
            }
        }
        return 0;
    }
}
