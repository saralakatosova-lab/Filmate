package sk.upjs.ics.videnyFilm;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import sk.upjs.ics.Factory;
import sk.upjs.ics.interpret.Interpret;
import sk.upjs.ics.interpretVoFilme.InterpretVoFilmeDao;
import sk.upjs.ics.interpretVoFilme.Rola;

public class InfoOVidenomFilmeController {
    private final InterpretVoFilmeDao interpretVoFilmeDao = Factory.INSTANCE.getInterpretVoFilmeDao();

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
    private TextField datumPozretiaTextView;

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
    private TextArea poznamkyTextArea;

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

    public void nacitaj(VidenyFilm videnyFilm){
        reziserListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Interpret item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item.getMeno() + " "+ item.getPriezvisko());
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
                    setText(item.getMeno() + " "+ item.getPriezvisko());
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
                    setText(item.getMeno() + " "+ item.getPriezvisko());
                }
            }
        });


        nazovFilmuTextField.setText(videnyFilm.getFilm().getNazov());
        rokVydaniaTextField.setText(String.valueOf(videnyFilm.getFilm().getRokVydania()));
        dlzkaFilmuTextView.setText(videnyFilm.getFilm().getDlzkaFilmu().getHour() + "h " + videnyFilm.getFilm().getDlzkaFilmu().getMinute() + "m");
        datumPozretiaTextView.setText(videnyFilm.getDatumPozretia().getDayOfMonth() + ". "+ videnyFilm.getDatumPozretia().getMonthValue()+". "+videnyFilm.getDatumPozretia().getYear());
        zanerTextField.setText(videnyFilm.getFilm().getZaner().getNazov());

        videnyFilm.getFilm().setInterpreti(interpretVoFilmeDao.najdiInterpretovFilmu(videnyFilm.getFilm().getId()));
        var interpreti = videnyFilm.getFilm().getInterpreti();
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

        krajinaTextField.setText(videnyFilm.getFilm().getKrajinaPovodu().getKrajina());
        poznamkyTextArea.setText(videnyFilm.getPoznamky());

        CheckBox[] checkBoxes = new CheckBox[]{Hodnotenie1,Hodnotenie2, Hodnotenie3, Hodnotenie4, Hodnotenie5};
        for (int i = 0; i < videnyFilm.getHodnotenie(); i++) {
            checkBoxes[i].setSelected(true);
        }
    }

}
