package sk.upjs.ics.film;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import sk.upjs.ics.Factory;

public class FilmyVZoznameViewController {

    private final FilmDao filmDao = Factory.INSTANCE.getFilmDao();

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
    private CheckBox oznacienieCheckBox;

    @FXML
    void oznacenieCheckBoxAction(ActionEvent event) {
        // otvori okno pridanie videneho filmu toto okno zatial zablokuje
        // po navrate sa znova inicializuju checkboxy
    }

    @FXML
    void spatActionButton(ActionEvent event) {
        // zobrazi okno View toto okno zavrie
    }

    @FXML
    void zdielatZoznamActionButton(ActionEvent event) {
        //otvori okno ZdielanieView toto okno zablokuje
    }

    @FXML
    void initialize(){
        // nacita z databazy filmy ulozene v tabulke filmy v zozname pre dane id zoznamu do check boxov, ktore nastavi na viditelne/vytvori nove a prida im action
        // ked je dane id filmu medzi videnymi pre aktualneho pouzivatela tak chcek box oznaci na true (pre kazdu polozku zoznamu vyhladaj ci je toto id vo VidenyFilm)
    }

}
