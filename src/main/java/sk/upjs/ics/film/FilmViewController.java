package sk.upjs.ics.film;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import sk.upjs.ics.Factory;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.ComboBox;
import sk.upjs.ics.LanguageLoader;
import sk.upjs.ics.StyleLoader;
import sk.upjs.ics.interpret.Interpret;
import sk.upjs.ics.interpret.InterpretDao;
import sk.upjs.ics.interpretVoFilme.InterpretVoFilmeDao;
import sk.upjs.ics.krajina.Krajina;
import sk.upjs.ics.zaner.Zaner;
import sk.upjs.ics.zaner.ZanerDao;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FilmViewController {

    private final FilmDao filmDao = Factory.INSTANCE.getFilmDao();
    private final ZanerDao zanerDao = Factory.INSTANCE.getZanerDao();
    private final InterpretDao interpretDao = Factory.INSTANCE.getInterpretDao();
    private final InterpretVoFilmeDao interpretVoFilmeDao = Factory.INSTANCE.getInterpretVoFilmeDao();

    private final FilmModel filmModel = new FilmModel();

    private FilmService service = new FilmService();

    @FXML
    private Button databazaFilmovButton;

    @FXML
    private ListView<Film> databazaFilmovListView;

    @FXML
    private Button mojeZoznamyButton;

    @FXML
    private Button statistikaButton;

    @FXML
    private Button videneFilmyButton;

    @FXML
    private Button novyFilmButton;

    @FXML
    private ComboBox<String> kategoriaComboBox;

    @FXML
    private ComboBox<Object> hodnotaComboBox;

    @FXML
    void onKategoriaAction(ActionEvent event) {
        if(!kategoriaComboBox.getValue().equals("-Vyberte kategóriu-")) {
            hodnotaComboBox.setDisable(false);
            hodnotaComboBox.getItems().clear();
            switch (kategoriaComboBox.getValue()) {
                case "Žáner":
                    List<Zaner> zanre = new ArrayList<>(service.najdiZanre());
                    hodnotaComboBox.getItems().addAll(zanre);
                    break;
                case "Rok vydania":
                    List<Integer> roky = new ArrayList<>(service.najdiRoky());
                    hodnotaComboBox.getItems().addAll(roky);
                    break;
                case "Krajina pôvodu":
                    List<Krajina> krajiny = new ArrayList<>(service.najdiKrajiny());
                    hodnotaComboBox.getItems().addAll(krajiny);
                    break;
                case "Interpret":
                    List<Interpret> interpreti = new ArrayList<>(interpretDao.findAll());
                    hodnotaComboBox.getItems().addAll(interpreti);
                    break;
                default:
                    break;
            }
        } else{
            hodnotaComboBox.getSelectionModel().clearSelection();
            hodnotaComboBox.setDisable(true);
            nacitajFilmy();
        }
    }

    @FXML
    void onHodnotaAction(ActionEvent event) {
        List<Film> filmy = new ArrayList<>();
        Object hodnota = hodnotaComboBox.getValue();
        switch (kategoriaComboBox.getValue()) {
            case "Žáner":
                if(hodnota instanceof Zaner z) {
                    filmy.addAll(filmDao.filtrujPodlaZanerId(z.getId()));
                }
                break;
            case "Rok vydania":
                if(hodnota instanceof Integer rok) {
                    filmy.addAll(filmDao.filtrujPodlaRoku(rok));
                }
                break;
            case "Krajina pôvodu":
                if(hodnota instanceof Krajina k) {
                    filmy.addAll(filmDao.filtrujPodlaKrajinaId(k.getId()));
                }
                break;
            case "Interpret":
                if(hodnota instanceof Interpret i) {
                    filmy.addAll(service.najdiFilmySInterpretom(interpretVoFilmeDao.najdiPodlaId(i.getId())));
                }
                break;
            default:
                break;
        }
        filmModel.setPage(filmy);
    }

    @FXML
    void novyFilmButtonAction(ActionEvent event){
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/NovyFilmView.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat NovyFilmView.fxml", e);
        }
        var controller = (NovyFilmViewController) loader.getController();

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);
        stage.setResizable(false);


        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Pridanie noveho filmu");

        stage.setScene(scene);

        stage.showAndWait();

        if(controller.getFilm()!=null){
            nacitajFilmy();
        }
    }

    @FXML
    void mojeZoznamyActionButton(ActionEvent event) {
        // otvori okno moje zoznamy
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/View.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat View.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);

        mojeZoznamyButton.getScene().getWindow().hide();
        stage.setTitle("Moje zoznamy");

        stage.setScene(scene);

        stage.show();
    }

    @FXML
    void statistikaActionButton(ActionEvent event) {
        //spusti okno statistikaView
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/StatistikaView.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat StatistikaView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);

        statistikaButton.getScene().getWindow().hide();
        stage.setTitle("Štatistika");

        stage.setScene(scene);

        stage.show();
    }

    @FXML
    void videneFilmyActionButton(ActionEvent event) {
        // spusti okno videneFilmyView
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/videnyFilm/VideneFilmyView.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat VideneFilmyView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);

        videneFilmyButton.getScene().getWindow().hide();
        stage.setTitle("Videné filmy");

        stage.setScene(scene);
        stage.show();
    }

    private void nacitajFilmy() {
        var zoznamFilmovPage = filmDao.findAll();
        filmModel.setPage(zoznamFilmovPage);
    }

    @FXML
    private void onFilmClicked(MouseEvent event){
        if (event.getClickCount() == 2) {
            var film = databazaFilmovListView.getSelectionModel().getSelectedItem();
            nacitajFilm(film);
        }
    }

    private void nacitajFilm(Film film){
        // nacita okno filmyVZoznameView
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/infoOFilmeView.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat infoOFilmeView.fxml", e);
        }

        var controller = (InfoOFilmeController) loader.getController();

        controller.nacitaj(film);

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);

        stage.initModality(Modality.APPLICATION_MODAL);

        stage.setTitle("Info o filme");

        stage.setScene(scene);

        stage.showAndWait();
    }

    @FXML
    void initialize(){
        databazaFilmovButton.setDisable(true);


        kategoriaComboBox.getItems().clear();
        ObservableList<String> kategorie = FXCollections.observableArrayList();
        kategorie.add("-Vyberte kategóriu-");
        kategorie.add("Interpret");
        kategorie.add("Krajina pôvodu");
        kategorie.add("Rok vydania");
        kategorie.add("Žáner");

        kategoriaComboBox.setItems(kategorie);

        databazaFilmovListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Film item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item.getNazov() + " (" + item.getRokVydania() + ")");
                }
            }
        });

        databazaFilmovListView.itemsProperty().bindBidirectional(filmModel.zoznamyProperty());
        nacitajFilmy();
    }
}
