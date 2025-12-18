package sk.upjs.ics.film;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.kordamp.ikonli.bootstrapicons.BootstrapIcons;
import org.kordamp.ikonli.javafx.FontIcon;
import sk.upjs.ics.Factory;
import sk.upjs.ics.LanguageLoader;
import sk.upjs.ics.StyleLoader;
import sk.upjs.ics.pouzivatel.PouzivatelDao;
import sk.upjs.ics.pouzivatel.ZdielanieViewController;
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.spravaZoznamov.SpravaZoznamov;
import sk.upjs.ics.spravaZoznamov.SpravaZoznamovDao;
import sk.upjs.ics.videnyFilm.PridanieVidenehoFilmuViewController;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmovDao;

import java.io.IOException;
import java.util.Optional;

public class FilmyVZoznameViewController {

    private final FilmyVZoznameModel model = new FilmyVZoznameModel();
    private final SpravaZoznamovDao spravaZoznamovDao = Factory.INSTANCE.getSpravaZoznamovDao();
    private final ZoznamFilmovDao zoznamFilmovDao = Factory.INSTANCE.getZoznamFilmovDao();
    private final FilmDao filmDao = Factory.INSTANCE.getFilmDao();
    private final PouzivatelDao pouzivatelDao = Factory.INSTANCE.getPouzivatelDao();

    @FXML
    private VBox filmyVBox;

    @FXML
    private Label nazovZoznamuLabel;

    @FXML
    private Label popisLabel;

    @FXML
    private Label vlastnikLabel;

    @FXML
    private Button spatButton;

    @FXML
    private Button zdielatZoznamButton;

    @FXML
    private ComboBox<Film> filmComboBox;

    @FXML
    private Button pridatNovyFilmButton;

    @FXML
    private Button potvrdeniePridaniaFilmuButton;


    @FXML
    void PridatNovyFilmActionButton(ActionEvent event) {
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
            zoznamFilmovDao.pridajFilmDoZoznamu(model.getZf(),controller.getFilm());
            nacitaj(model.getZf());
        }
    }
    @FXML
    void PotvrditPridanieActionButton(ActionEvent event) {
        if (filmDao.najdiVsetkyZoZoznamu(model.getZf().getId()).contains(model.getPridanyFilm())){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Chyba");
            alert.setHeaderText("Nie je možné uložiť!");
            alert.setContentText("Vybraný film sa už nachádza v tomto zozname.");
            alert.show();
            filmComboBox.getSelectionModel().clearSelection();
            potvrdeniePridaniaFilmuButton.setDisable(true);
            return;
        }
        zoznamFilmovDao.pridajFilmDoZoznamu(model.getZf(), model.getPridanyFilm());
        model.setPridanyFilm(null);
        filmComboBox.getSelectionModel().clearSelection();
        potvrdeniePridaniaFilmuButton.setDisable(true);
        nacitaj(model.getZf());
    }

    @FXML
    void onFilmComboBox(ActionEvent event){
        model.setPridanyFilm(filmComboBox.getValue());
        potvrdeniePridaniaFilmuButton.setDisable(false);
    }

    @FXML
    void spatActionButton(ActionEvent event) {
        spatButton.getScene().getWindow().hide();
    }

    @FXML
    void zdielatZoznamActionButton(ActionEvent event) {
        //otvori okno ZdielanieView toto okno zablokuje
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/pouzivatel/ZdielanieView.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat ZdielanieView.fxml", e);
        }
        var controller = (ZdielanieViewController) loader.getController();
        controller.setZoznam(model.getZf());

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);
        stage.setResizable(false);

        stage.initModality(Modality.APPLICATION_MODAL);

        stage.setTitle("Zdieľanie zoznamu");

        stage.setScene(scene);

        stage.showAndWait();
    }

    public void nacitaj(ZoznamFilmov aktualnyZoznamFilmov) {
        this.model.nacitaj(aktualnyZoznamFilmov);

        potvrdeniePridaniaFilmuButton.setDisable(true);
        nazovZoznamuLabel.setText(aktualnyZoznamFilmov.getNazov());
        popisLabel.setText(aktualnyZoznamFilmov.getPopis());
        filmyVBox.getChildren().clear();
        SpravaZoznamov spravaZoznamu = spravaZoznamovDao.najdiZoznamNaSpravu(aktualnyZoznamFilmov.getId(), Auth.INSTANCE.getAktualnyPouzivatel().getId());

        if (!spravaZoznamu.isVlastnik()) {
            zdielatZoznamButton.setDisable(true);
            vlastnikLabel.setText("Tento zoznam s tebou zdieľal používateľ " +
                    pouzivatelDao.findById(spravaZoznamovDao.najdiVlastnikaZoznamu(aktualnyZoznamFilmov.getId())).getUsername() + ".");

        }else{
            vlastnikLabel.setText("Si vlastníkom tohto zoznamu, môžeš mazať filmy alebo ho zdieľať s ostatnými používateľmi.");
        }

        if(aktualnyZoznamFilmov.getZoznamFilmov() == null || aktualnyZoznamFilmov.getZoznamFilmov().isEmpty()){
            var label = new Label(" V zozname nie sú uložené žiadne filmy.");
            filmyVBox.getChildren().add(label);
        } else {
            for (var film : aktualnyZoznamFilmov.getZoznamFilmov()) {
                var hbox = new HBox(20);

                var checkBox = new CheckBox(film.getNazov() + " (" + film.getRokVydania() + ") ");
                var property = model.videnyFilm(film);
                checkBox.selectedProperty().bindBidirectional(property);
                if (property.get()) {
                    checkBox.setDisable(true);
                }

                checkBox.selectedProperty().addListener((obs, oldVal, newVal) -> {
                    if (newVal && !oldVal) {
                        boolean ulozene = pridajFilmAkoVideny(film);
                        if (ulozene) {
                            property.set(true);
                            checkBox.setDisable(true);
                        } else {
                            property.set(false);
                        }
                    }
                });
                hbox.getChildren().add(checkBox);

                if (spravaZoznamu.isVlastnik()) {
                    var vymaz = new Button();
                    vymaz.setGraphic(FontIcon.of(BootstrapIcons.TRASH));
                    vymaz.setOnAction(event -> {
                        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                        alert.setTitle("Vymazanie");
                        alert.setHeaderText("Naozaj chcete vymazať?");

                        Optional<ButtonType> result = alert.showAndWait();

                        if (result.isPresent() && result.get() == ButtonType.OK) {
                            zoznamFilmovDao.odstranFilmZoZoznamu(aktualnyZoznamFilmov, film);
                            filmyVBox.getChildren().remove(hbox);
                        }
                    });
                    hbox.getChildren().add(vymaz);
                }
                filmyVBox.getChildren().add(hbox);
            }
        }
    }

    public boolean pridajFilmAkoVideny(Film film){
        try {
            var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/videnyFilm/PridanieVidenehoFilmuView.fxml"), LanguageLoader.getBundle());

            Parent pane = loader.load();

            var controller = (PridanieVidenehoFilmuViewController) loader.getController();
            controller.setFilm(film);

            var scene = new Scene(pane);
            var stage = new Stage();
            StyleLoader.apply(scene);
            stage.setResizable(false);

            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Pridanie videneho filmu");

            stage.setScene(scene);

            stage.showAndWait();
            return controller.isJeUlozene();

        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat PridanieVidenehoFilmuView.fxml", e);
        }
    }

    @FXML
    void initialize() {
        filmComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Film film) {
                if (film == null) {
                    return "";
                }
                return film.getNazov() + " (" + film.getRokVydania() + ")";
            }

            @Override
            public Film fromString(String s) {
                for (Film film : filmComboBox.getItems()) {
                    if ((film.getNazov() + " (" + film.getRokVydania() + ")").equals(s)) {
                        return film;
                    }
                }
                return null;
            }
        });

        var filmyZDao = FXCollections.observableArrayList(filmDao.findAll());
        filmComboBox.getItems().addAll(filmyZDao);

        potvrdeniePridaniaFilmuButton.setGraphic(FontIcon.of(BootstrapIcons.CHECK));
    }
}

