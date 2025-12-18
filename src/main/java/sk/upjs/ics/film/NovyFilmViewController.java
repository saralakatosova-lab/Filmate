package sk.upjs.ics.film;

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
import lombok.Getter;
import sk.upjs.ics.Factory;
import sk.upjs.ics.LanguageLoader;
import sk.upjs.ics.StyleLoader;
import sk.upjs.ics.interpret.Interpret;
import sk.upjs.ics.interpret.InterpretDao;
import sk.upjs.ics.interpret.InterpretViewController;
import sk.upjs.ics.interpretVoFilme.InterpretVoFilmeDao;
import sk.upjs.ics.interpretVoFilme.Rola;
import sk.upjs.ics.krajina.Krajina;
import sk.upjs.ics.krajina.KrajinaDao;
import sk.upjs.ics.zaner.Zaner;
import sk.upjs.ics.zaner.ZanerDao;

import java.io.IOException;
import java.time.LocalTime;

public class NovyFilmViewController {

    private final InterpretVoFilmeDao interpretVoFilmeDao = Factory.INSTANCE.getInterpretVoFilmeDao();
    private final InterpretDao interpretDao = Factory.INSTANCE.getInterpretDao();
    private final ZanerDao zanerDao = Factory.INSTANCE.getZanerDao();
    private final KrajinaDao krajinaDao = Factory.INSTANCE.getKrajinaDao();
    private final FilmDao filmDao = Factory.INSTANCE.getFilmDao();

    private final ObservableList<Interpret> reziseri = FXCollections.observableArrayList();
    private final ObservableList<Interpret> hudba = FXCollections.observableArrayList();
    private final ObservableList<Interpret> herci = FXCollections.observableArrayList();

    @Getter
    private Film film = null;

    @FXML
    private ListView<Interpret> reziserListView;

    void alertOkno(){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Chyba");
        alert.setHeaderText("Interpret uz bol pridany!");
        alert.showAndWait();
    }

    @FXML
    private ListView<Interpret> hudbaListView;

    @FXML
    private ListView<Interpret> herciListView;

    @FXML
    private TextField dlzkaFilmuTextView;

    @FXML
    private ComboBox<Interpret> reziserComboBox;

    @FXML
    private ComboBox<Interpret> herciComboBox;

    @FXML
    private ComboBox<Interpret> hudbaComboBox;

    @FXML
    private ComboBox<Krajina> krajinaComboBox;

    @FXML
    private ComboBox<Zaner> zanerComboBox;

    @FXML
    private TextField nazovFilmuTextField;

    @FXML
    private Button pridatHercaButton;

    @FXML
    private Button pridatHudbuButton;

    @FXML
    private Button pridatReziseraButton;

    @FXML
    private TextField rokVydaniaTextField;

    @FXML
    private Button ulozitButton;


    private Interpret otvorOknoInterpret(){
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/InterpretView.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat InterpretView.fxml", e);
        }

        InterpretViewController controller = loader.getController();

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);
        stage.setResizable(false);

        stage.initModality(Modality.APPLICATION_MODAL);

        stage.setTitle("Interpret");

        stage.setScene(scene);

        stage.showAndWait();
        return controller.getInterpret();
    }

    @FXML
    void pridatHercaActionButton(ActionEvent event) {
        Interpret interpret = otvorOknoInterpret();
        if(interpret != null){
            herci.add(interpret);
            var interpreti = interpretDao.findAll();
            herciComboBox.getItems().clear();
            herciComboBox.getItems().addAll(interpreti);
            hudbaComboBox.getItems().clear();
            hudbaComboBox.getItems().addAll(interpreti);
            reziserComboBox.getItems().clear();
            reziserComboBox.getItems().addAll(interpreti);
        }
    }

    @FXML
    void pridatHudbuActionButton(ActionEvent event) {
        Interpret interpret = otvorOknoInterpret();
        if(interpret != null){
            hudba.add(interpret);
            var interpreti = interpretDao.findAll();
            herciComboBox.getItems().clear();
            herciComboBox.getItems().addAll(interpreti);
            hudbaComboBox.getItems().clear();
            hudbaComboBox.getItems().addAll(interpreti);
            reziserComboBox.getItems().clear();
            reziserComboBox.getItems().addAll(interpreti);
        }
    }

    @FXML
    void pridatReziseraActionButton(ActionEvent event) {
        Interpret interpret = otvorOknoInterpret();
        if(interpret != null){
            reziseri.add(interpret);
            var interpreti = interpretDao.findAll();
            herciComboBox.getItems().clear();
            herciComboBox.getItems().addAll(interpreti);
            hudbaComboBox.getItems().clear();
            hudbaComboBox.getItems().addAll(interpreti);
            reziserComboBox.getItems().clear();
            reziserComboBox.getItems().addAll(interpreti);
        }
    }

    @FXML
    void herciComboBoxAction(ActionEvent event) {
        var vyber = herciComboBox.getValue();
        if (vyber == null) {
            return;
        }
        if (herci.contains(vyber)) {
            alertOkno();
            return;
        }
        herci.add(vyber);
    }

    @FXML
    void onHerciClicked(MouseEvent event) {
        if (event.getClickCount() == 2) {
            herci.remove(herciListView.getSelectionModel().getSelectedItem());
        }
    }

    @FXML
    void hudbaComboBoxAction(ActionEvent event) {
        var vyber = hudbaComboBox.getValue();
        if (vyber == null) {
            return;
        }
        if (hudba.contains(vyber)) {
            alertOkno();
            return;
        }
        hudba.add(vyber);
    }

    @FXML
    void onHudbaClicked(MouseEvent event) {
        if (event.getClickCount() == 2) {
            hudba.remove(hudbaListView.getSelectionModel().getSelectedItem());
        }
    }

    @FXML
    void reziserComboBoxAction(ActionEvent event) {
        var vyber = reziserComboBox.getValue();
        if (vyber == null) {
            return;
        }
        if (reziseri.contains(vyber)) {
            alertOkno();
            return;
        }
        reziseri.add(vyber);
    }

    @FXML
    void onReziserClicked(MouseEvent event) {
        if (event.getClickCount() == 2) {
            reziseri.remove(reziserListView.getSelectionModel().getSelectedItem());
        }
    }

    @FXML
    void initialize() {
        herciComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Interpret interpret) {
                if (interpret == null) {
                    return "";
                }
                return interpret.getMeno() + " " + interpret.getPriezvisko();
            }

            @Override
            public Interpret fromString(String s) {
                for (Interpret ivf : herciComboBox.getItems()) {
                    if ((ivf.getMeno() + " " + ivf.getPriezvisko()).equals(s)) {
                        return ivf;
                    }
                }
                return null;
            }
        });

        hudbaComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Interpret interpret) {
                if (interpret == null) {
                    return "";
                }

                return interpret.getMeno() + " " + interpret.getPriezvisko();
            }

            @Override
            public Interpret fromString(String s) {
                for (Interpret ivf : hudbaComboBox.getItems()) {
                    if ((ivf.getMeno() + " " + ivf.getPriezvisko()).equals(s)) {
                        return ivf;
                    }
                }
                return null;
            }
        });

        reziserComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Interpret interpret) {
                if (interpret == null) {
                    return "";
                }

                return interpret.getMeno() + " " + interpret.getPriezvisko();
            }

            @Override
            public Interpret fromString(String s) {
                for (Interpret ivf : reziserComboBox.getItems()) {
                    if ((ivf.getMeno() + " " + ivf.getPriezvisko()).equals(s)) {
                        return ivf;
                    }
                }
                return null;
            }
        });

        zanerComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Zaner zaner) {
                if (zaner == null) {
                    return "";
                }

                return zaner.getNazov();
            }

            @Override
            public Zaner fromString(String s) {
                for (Zaner z : zanerComboBox.getItems()) {
                    if (z.getNazov().equals(s)) {
                        return z;
                    }
                }
                return null;
            }
        });

        krajinaComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Krajina krajina) {
                if (krajina == null) {
                    return "";
                }

                return krajina.getKrajina();
            }

            @Override
            public Krajina fromString(String s) {
                for (Krajina k : krajinaComboBox.getItems()) {
                    if (k.getKrajina().equals(s)) {
                        return k;
                    }
                }
                return null;
            }
        });

        herciListView.setCellFactory(lv -> new ListCell<Interpret>() {
            @Override
            protected void updateItem(Interpret ivf, boolean empty) {
                super.updateItem(ivf, empty);

                if (empty || ivf == null) {
                    setText(null);
                } else {
                    setText(ivf.getMeno() + " " + ivf.getPriezvisko());
                }
            }
        });

        hudbaListView.setCellFactory(lv -> new ListCell<Interpret>() {
            @Override
            protected void updateItem(Interpret ivf, boolean empty) {
                super.updateItem(ivf, empty);

                if (empty || ivf == null) {
                    setText(null);
                } else {
                    setText(ivf.getMeno() + " " + ivf.getPriezvisko());
                }
            }
        });

        reziserListView.setCellFactory(lv -> new ListCell<Interpret>() {
            @Override
            protected void updateItem(Interpret ivf, boolean empty) {
                super.updateItem(ivf, empty);

                if (empty || ivf == null) {
                    setText(null);
                } else {
                    setText(ivf.getMeno() + " " + ivf.getPriezvisko());
                }
            }
        });

        var interpreti = interpretDao.findAll();
        herciComboBox.getItems().addAll(interpreti);
        hudbaComboBox.getItems().addAll(interpreti);
        reziserComboBox.getItems().addAll(interpreti);

        var zanreZDao = zanerDao.findAll();
        zanerComboBox.getItems().addAll(zanreZDao);

        var krajiny = krajinaDao.findAll();
        krajinaComboBox.getItems().addAll(krajiny);

        herciListView.setItems(herci);
        hudbaListView.setItems(hudba);
        reziserListView.setItems(reziseri);
    }

    @FXML
    void ulozitActionButton(ActionEvent event) {
        if (nazovFilmuTextField.getText() == null || nazovFilmuTextField.getText().isBlank()
                || rokVydaniaTextField.getText() == null || rokVydaniaTextField.getText().isBlank()
                || dlzkaFilmuTextView.getText() == null || dlzkaFilmuTextView.getText().isBlank()
                || krajinaComboBox.getValue() == null || zanerComboBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Chyba");
            alert.setHeaderText("Nie je možné uložiť!");
            alert.setContentText("Vyplň všetky povinne polia.");
            alert.show();
            return;
        }

        int rok;
        try {
            rok = Integer.parseInt(rokVydaniaTextField.getText());
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Chyba");
            alert.setHeaderText("Nie je možné uložiť!");
            alert.setContentText("Rok vydania nie je číslo.");
            alert.show();
            return;
        }

        if(filmDao.najdiPodlaNazvuARoku(nazovFilmuTextField.getText(),rok) != null){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Chyba");
            alert.setHeaderText("Nie je možné uložiť!");
            alert.setContentText("Film so zadaným názvom a rokom sa už nachádza v databáze.");
            alert.show();
            return;
        }

        try {
            String[] cas = dlzkaFilmuTextView.getText().split(":");
            if (cas.length != 2 || cas[0].length() != 2 || cas[1].length() != 2) {
                throw new IllegalArgumentException();
            }

            int hodiny = Integer.parseInt(cas[0]);
            int minuty = Integer.parseInt(cas[1]);

            if (hodiny < 0 || minuty < 0 || minuty > 59) {
                throw new IllegalArgumentException();
            }

        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Chyba");
            alert.setHeaderText("Nie je možné uložiť!");
            alert.setContentText("Datum nemá vhodný formát.");
            alert.show();
            return;
        }

        var filmik = new Film();
        filmik.setNazov(nazovFilmuTextField.getText());
        filmik.setRokVydania(Integer.parseInt(rokVydaniaTextField.getText()));
        filmik.setDlzkaFilmu(LocalTime.parse(dlzkaFilmuTextView.getText()));
        filmik.setKrajinaPovodu(krajinaComboBox.getValue());
        filmik.setZaner(zanerComboBox.getValue());
        filmDao.vytvorFilm(filmik);
        interpretVoFilmeDao.vytvorInterpretaVoFilme(filmik.getId(), reziseri, Rola.REZISER);
        interpretVoFilmeDao.vytvorInterpretaVoFilme(filmik.getId(), hudba, Rola.HUDBA);
        interpretVoFilmeDao.vytvorInterpretaVoFilme(filmik.getId(), herci, Rola.HEREC);
        this.film=filmik;
        ulozitButton.getScene().getWindow().hide();
    }

}
