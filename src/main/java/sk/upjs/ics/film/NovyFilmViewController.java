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
import sk.upjs.ics.interpret.Interpret;
import sk.upjs.ics.interpret.InterpretDao;
import sk.upjs.ics.interpretVoFilme.InterpretVoFilme;
import sk.upjs.ics.interpretVoFilme.InterpretVoFilmeDao;
import sk.upjs.ics.krajina.Krajina;
import sk.upjs.ics.krajina.KrajinaDao;
import sk.upjs.ics.pouzivatel.Pouzivatel;
import sk.upjs.ics.zaner.Zaner;
import sk.upjs.ics.zaner.ZanerDao;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class NovyFilmViewController {

    private final InterpretVoFilmeDao interpretVoFilmeDao = Factory.INSTANCE.getInterpretVoFilmeDao();
    private final InterpretDao interpretDao = Factory.INSTANCE.getInterpretDao();
    private final ZanerDao zanerDao = Factory.INSTANCE.getZanerDao();
    private final KrajinaDao krajinaDao = Factory.INSTANCE.getKrajinaDao();

    private final List<Interpret> reziseri = new ArrayList<>();
    private final List<Interpret> hudba = new ArrayList<>();
    private final List<Interpret> herci = new ArrayList<>();

    private final List<Zaner> zanre = new ArrayList<>();

    @Getter
    private boolean jeUlozene = false;

    @FXML
    private ListView<Interpret> reziserListView;

    @FXML
    void onReziserClicked(ActionEvent event) {
        reziseri.add(reziserComboBox.getValue());
        nacitajReziserov();
    }

    @FXML
    private ListView<Interpret> hudbaListView;

    @FXML
    void onHudbaClicked(ActionEvent event) {
        hudba.add(hudbaComboBox.getValue());
        nacitajHudbu();
    }

    @FXML
    private ListView<Interpret> herciListView;

    @FXML
    void onHerciClicked(ActionEvent event) {
        herci.add(herciComboBox.getValue());
        nacitajHercov();
    }

    @FXML
    private ListView<Zaner> zanerListView;

    @FXML
    void onZanerClicked(ActionEvent event) {
        zanre.add(zanerComboBox.getValue());
        nacitajZanre();
    }

    @FXML
    private TextField dlzkaFilmuTextView;

    @FXML
    private ComboBox<Interpret> herciComboBox;

    @FXML
    private ComboBox<Interpret> hudbaComboBox;

    @FXML
    private ChoiceBox<Krajina> krajinaChoiceBox;

    @FXML
    private ComboBox<Interpret> reziserComboBox;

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

    @FXML
    private ComboBox<Zaner> zanerComboBox;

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
    void herciComboBoxAction(ActionEvent event) {
        herci.add(herciComboBox.getValue());
        nacitajHercov();
    }

    @FXML
    void onHerciClicked(MouseEvent event) {
        if (event.getClickCount() == 2) {
            herci.remove(herciListView.getSelectionModel().getSelectedItem());
            nacitajHercov();
        }
    }

    @FXML
    void hudbaComboBoxAction(ActionEvent event) {
        hudba.add(hudbaComboBox.getValue());
        nacitajHudbu();
    }

    @FXML
    void onHudbaClicked(MouseEvent event) {
        if (event.getClickCount() == 2) {
            hudba.remove(hudbaListView.getSelectionModel().getSelectedItem());
            nacitajHudbu();
        }
    }

    @FXML
    void reziserComboBoxAction(ActionEvent event) {
        reziseri.add(reziserComboBox.getValue());
        nacitajReziserov();
    }

    @FXML
    void onReziserClicked(MouseEvent event) {
        if (event.getClickCount() == 2) {
            reziseri.remove(reziserListView.getSelectionModel().getSelectedItem());
            nacitajReziserov();
        }
    }

    @FXML
    void zanerComboBoxAction(ActionEvent event) {
        zanre.add(zanerComboBox.getValue());
        nacitajZanre();
    }

    @FXML
    void onZanerClicked(MouseEvent event) {
        if (event.getClickCount() == 2) {
            zanre.remove(zanerListView.getSelectionModel().getSelectedItem());
            nacitajZanre();
        }
    }

    @FXML
    void ulozitActionButton(ActionEvent event) {
        jeUlozene=true;
        ulozitButton.getScene().getWindow().hide();
    }

    private void nacitajReziserov() {
        reziserListView.setVisible(true);
        reziserListView.getItems().clear();
        ObservableList<Interpret> reziseriOL = FXCollections.observableArrayList(reziseri);
        reziserListView.getItems().addAll(reziseriOL);
    }

    private void nacitajHudbu() {
        hudbaListView.setVisible(true);
        hudbaListView.getItems().clear();
        ObservableList<Interpret> hudbaOL = FXCollections.observableArrayList(hudba);
        hudbaListView.getItems().addAll(hudbaOL);
    }

    private void nacitajHercov() {
        herciListView.setVisible(true);
        herciListView.getItems().clear();
        ObservableList<Interpret> herciOL = FXCollections.observableArrayList(herci);
        herciListView.getItems().addAll(herciOL);
    }

    private void nacitajZanre() {
        zanerListView.setVisible(true);
        zanerListView.getItems().clear();
        ObservableList<Zaner> zanreOL = FXCollections.observableArrayList(zanre);
        zanerListView.getItems().addAll(zanreOL);
    }

    @FXML
    void initialize() {
        herciComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Interpret interpret) {
                if (interpret == null) {
                    return "";
                }

                return interpret.getMeno() + " " +interpret.getPriezvisko();
            }

            @Override
            public Interpret fromString(String s) {
                for (Interpret ivf : herciComboBox.getItems()) {
                    if ((ivf.getMeno() + " " +ivf.getPriezvisko()).equals(s)) {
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

                return interpret.getMeno() + " " +interpret.getPriezvisko();
            }

            @Override
            public Interpret fromString(String s) {
                for (Interpret ivf : hudbaComboBox.getItems()) {
                    if ((ivf.getMeno() + " " +ivf.getPriezvisko()).equals(s)) {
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

                return interpret.getMeno() + " " +interpret.getPriezvisko();
            }

            @Override
            public Interpret fromString(String s) {
                for (Interpret ivf : reziserComboBox.getItems()) {
                    if ((ivf.getMeno() + " " +ivf.getPriezvisko()).equals(s)) {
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

        krajinaChoiceBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Krajina krajina) {
                if (krajina == null) {
                    return "";
                }

                return krajina.getKrajina();
            }

            @Override
            public Krajina fromString(String s) {
                for (Krajina k : krajinaChoiceBox.getItems()) {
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

        zanerListView.setCellFactory(lv -> new ListCell<Zaner>() {
            @Override
            protected void updateItem(Zaner zaner, boolean empty) {
                super.updateItem(zaner, empty);

                if (empty || zaner == null) {
                    setText(null);
                } else {
                    setText(zaner.getNazov());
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
        krajinaChoiceBox.getItems().addAll(krajiny);
    }

}
