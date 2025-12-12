package sk.upjs.ics.zoznamFilmov;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import sk.upjs.ics.Factory;
import sk.upjs.ics.film.Film;
import sk.upjs.ics.film.FilmDao;
import sk.upjs.ics.film.InterpretViewController;
import sk.upjs.ics.film.NovyFilmViewController;
import sk.upjs.ics.pouzivatel.Pouzivatel;
import sk.upjs.ics.pouzivatel.PouzivatelDao;
import sk.upjs.ics.spravaZoznamov.SpravaZoznamovDao;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class NovyZoznamViewController {
    private final ZoznamFilmovDao zoznamFilmovDao = Factory.INSTANCE.getZoznamFilmovDao();
    private final SpravaZoznamovDao spravaZoznamovDao = Factory.INSTANCE.getSpravaZoznamovDao();
    private final PouzivatelDao pouzivatelDao = Factory.INSTANCE.getPouzivatelDao();
    private final FilmDao filmDao = Factory.INSTANCE.getFilmDao();

    private final ObservableList<Film> filmy = FXCollections.observableArrayList(new ArrayList<>());
    private final ObservableList<Pouzivatel> pouzivatelia = FXCollections.observableArrayList(new ArrayList<>());

    @FXML
    private ListView<Film> filmyListView;

    @FXML
    private ListView<Pouzivatel> pouzivateliaListView;

    @FXML
    private ComboBox<Film> filmyComboBox;

    @FXML
    private TextField nazovTextField;

    @FXML
    private TextArea popisTextField;

    @FXML
    private ComboBox<Pouzivatel> pouzivateliaComboBox;

    @FXML
    private Button pridanieNovehoFilmuButton;

    @FXML
    private Button ulozitButton;

    @FXML
    void onFilmyComboBoxAction(ActionEvent event) {
        var vybrany = filmyComboBox.getValue();
        if (vybrany != null) {
            if(filmy.contains(vybrany)){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Chyba");
                alert.setHeaderText("Film uz bol pridany!");
                alert.show();
            } else {
                filmy.add(vybrany);
            }
        }
    }

    @FXML
    void onFilmyClicked(MouseEvent event) {
        var vybrany = filmyListView.getSelectionModel().getSelectedItem();
        if (event.getClickCount() == 2) {
            filmy.remove(vybrany);
        }
    }

    @FXML
    void onPouzivateliaComboBoxAction(ActionEvent event) {
        var vybrany = pouzivateliaComboBox.getValue();
        if (vybrany!=null) {
            if(pouzivatelia.contains(vybrany)){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Chyba");
                alert.setHeaderText("Pouzivatel uz bol pridany!");
                alert.show();
            } else {
                pouzivatelia.add(vybrany);
            }
        }
    }

    @FXML
    void onPouzivatelClicked(MouseEvent event) {
        var vybrany = pouzivateliaListView.getSelectionModel().getSelectedItem();
        if (event.getClickCount() == 2) {
            pouzivatelia.remove(vybrany);
        }
    }

    @FXML
    void pridanieNovehoFilmuActionButton(ActionEvent event) {
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/NovyFilmView.fxml"));

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat NovyFilmView.fxml", e);
        }
        NovyFilmViewController controller = loader.getController();


        var scene = new Scene(pane);
        var stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Pridanie noveho filmu");

        stage.setScene(scene);

        stage.showAndWait();
        if(controller.getFilm() != null){
            filmy.add(controller.getFilm());
            var filmyZDao = FXCollections.observableArrayList(filmDao.findAll());
            filmyComboBox.getItems().clear();
            filmyComboBox.getItems().addAll(filmyZDao);
        }
    }

    @FXML
    void ulozitActionButton(ActionEvent event) {
        if (nazovTextField.getText() == null || nazovTextField.getText().isBlank()
                || popisTextField.getText() == null || popisTextField.getText().isBlank()
                || filmy.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Chyba");
            alert.setHeaderText("Nie je možné uložiť!");
            alert.setContentText("Vyplň všetky povinne polia.");
            alert.show();
            return;
        }
        ZoznamFilmov zf = zoznamFilmovDao.vytvorNovyZoznam(nazovTextField.getText(), popisTextField.getText());

        zoznamFilmovDao.pridajZoznamuFilmy(zf, filmy);

        spravaZoznamovDao.nastavSpravuZoznamu(zf, pouzivatelia);

        ulozitButton.getScene().getWindow().hide();
    }

    @FXML
    void initialize() {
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

        filmyComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Film film) {
                if (film == null) {
                    return "";
                }

                return film.getNazov() + " (" + film.getRokVydania() + ") ";
            }

            @Override
            public Film fromString(String string) {
                for (Film film : filmyComboBox.getItems()) {
                    if ((film.getNazov() + " (" + film.getRokVydania() + ") ").equals(string)) {
                        return film;
                    }
                }
                return null;
            }
        });

        filmyListView.setCellFactory(lv -> new ListCell<Film>() {
            @Override
            protected void updateItem(Film film, boolean empty) {
                super.updateItem(film, empty);

                if (empty || film == null) {
                    setText(null);
                } else {
                    setText(film.getNazov() + " (" + film.getRokVydania() + ")");
                }
            }
        });

        pouzivateliaListView.setCellFactory(lv -> new ListCell<Pouzivatel>() {
            @Override
            protected void updateItem(Pouzivatel pouzivatel, boolean empty) {
                super.updateItem(pouzivatel, empty);

                if (empty || pouzivatel == null) {
                    setText(null);
                } else {
                    setText(pouzivatel.getUsername());
                }
            }
        });

        var pouzivateliaZDao = FXCollections.observableArrayList(pouzivatelDao.findAll());
        pouzivateliaComboBox.getItems().addAll(pouzivateliaZDao);

        var filmyZDao = FXCollections.observableArrayList(filmDao.findAll());
        filmyComboBox.getItems().addAll(filmyZDao);

        filmyListView.setItems(filmy);
        pouzivateliaListView.setItems(pouzivatelia);
    }
}
