package sk.upjs.ics.film;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import sk.upjs.ics.Factory;
import sk.upjs.ics.interpret.Interpret;
import sk.upjs.ics.interpretVoFilme.InterpretVoFilmeDao;
import sk.upjs.ics.interpretVoFilme.Rola;
import sk.upjs.ics.videnyFilm.VidenyFilm;

public class InfoOFilmeController {

    private final InterpretVoFilmeDao interpretVoFilmeDao = Factory.INSTANCE.getInterpretVoFilmeDao();


    @FXML
    private TextField dlzkaFilmuTextView;

    @FXML
    private ListView<Interpret> herciListView;

    @FXML
    private ListView<Interpret> hudbaListView;

    @FXML
    private TextField krajinaTextField;

    @FXML
    private TextField nazovFilmuTextField;

    @FXML
    private ListView<Interpret> reziserListView;

    @FXML
    private TextField rokVydaniaTextField;

    @FXML
    private Button ukoncitButton;

    @FXML
    private TextField zanerTextField;

    @FXML
    void ukoncitActionButton(ActionEvent event) {
        ukoncitButton.getScene().getWindow().hide();
    }

    public void nacitaj(Film film){
        reziserListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Interpret item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item.getPriezvisko() + " "+ item.getMeno());
                }
            }
        });

        hudbaListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Interpret item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item.getPriezvisko() + " "+ item.getMeno());
                }
            }
        });

        herciListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Interpret item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item.getPriezvisko() + " "+ item.getMeno());
                }
            }
        });


        nazovFilmuTextField.setText(film.getNazov());
        rokVydaniaTextField.setText(String.valueOf(film.getRokVydania()));
        dlzkaFilmuTextView.setText(film.getDlzkaFilmu().getHour() + "h " + film.getDlzkaFilmu().getMinute() + "m");
        zanerTextField.setText(film.getZaner().getNazov());

        film.setInterpreti(interpretVoFilmeDao.najdiInterpretovFilmu(film.getId()));
        var interpreti = film.getInterpreti();
        ObservableList<Interpret> reziseri = FXCollections.observableArrayList();
        ObservableList<Interpret> herci = FXCollections.observableArrayList();
        ObservableList<Interpret> hudba = FXCollections.observableArrayList();
        for(var interpret: interpreti){
            if(interpret.getRola() == Rola.HEREC){
                herci.add(interpret.getInterpret());
            }
            if(interpret.getRola() == Rola.REZISER){
                reziseri.add(interpret.getInterpret());
            }
            if(interpret.getRola()==Rola.HUDBA){
                hudba.add(interpret.getInterpret());
            }
        }
        reziserListView.setItems(reziseri);
        herciListView.setItems(herci);
        hudbaListView.setItems(hudba);

        krajinaTextField.setText(film.getKrajinaPovodu().getKrajina());
    }

}
