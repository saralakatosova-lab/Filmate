package sk.upjs.ics.film;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import sk.upjs.ics.Factory;
import sk.upjs.ics.LanguageLoader;
import sk.upjs.ics.StyleLoader;
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.videnyFilm.VidenyFilm;
import sk.upjs.ics.videnyFilm.VidenyFilmDao;

import java.io.IOException;
import java.util.*;

public class StatistikaViewController {
    private final VidenyFilmDao videnyFilmDao = Factory.INSTANCE.getVidenyFilmDao();
    private final FilmDao filmDao = Factory.INSTANCE.getFilmDao();

    private final StatistikaService statistikaService = new StatistikaService();

    private List<VidenyFilm> videneFilmyPouzivatela;

    @FXML
    private Button databazaFilmovButton;

    @FXML
    private Button mojeZoznamyButton;

    @FXML
    private Button statistikaButton;

    @FXML
    private VBox statistikaVBox;

    @FXML
    private Button videneFilmyButton;

    @FXML
    private ComboBox<Integer> vyberRokComboBox;

    @FXML
    private HBox dodatok;

    @FXML
    private Label pocetMinutLabel;

    @FXML
    private Label pocetPozretychFilmovLabel;

    @FXML
    private BarChart<String, Number> pocetPozretychFilmovChart;

    @FXML
    private CategoryAxis xFilmy;

    @FXML
    private NumberAxis yFilmy;

    @FXML
    private BarChart<String, Number> pocetPozretychMinutChart;

    @FXML
    private CategoryAxis xMinuty;

    @FXML
    private NumberAxis yMinuty;

    @FXML
    private HBox hboxGrafy;

    @FXML
    private PieChart filmyChart;

    @FXML
    private PieChart krajinyChart;

    @FXML
    private PieChart zanreChart;

    @FXML
    void databazaFilmovActionButton(ActionEvent event) {
        var loader = new FXMLLoader(getClass().getResource("/sk/upjs/ics/film/FilmyView.fxml"), LanguageLoader.getBundle());

        Parent pane;
        try {
            pane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat FilmyView.fxml", e);
        }

        var scene = new Scene(pane);
        var stage = new Stage();
        StyleLoader.apply(scene);

        databazaFilmovButton.getScene().getWindow().hide();
        stage.setTitle("Filmy");

        stage.setScene(scene);

        stage.show();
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

    @FXML
    void onVyberRokAction(Event event) {
        zobrazStatistiku();
    }

    private void zobrazStatistiku() {
        celkovaStatistika();

        hboxGrafy.setAlignment(Pos.CENTER);
        hboxGrafy.prefWidthProperty().bind(
                statistikaVBox.widthProperty().multiply(0.9)
        );
        HBox.setHgrow(hboxGrafy, Priority.ALWAYS);

        pocetPozretychFilmov();
        pocetPozretychMinut();

        zanreGraf();
        krajinyGraf();

        pocetPozretychZUlozenychFilmov();
    }

    private void pocetPozretychFilmov() {
        Map<String, Integer> mapaFilmov = statistikaService.vytvorMapuFilmov(videneFilmyPouzivatela, vyberRokComboBox.getValue());

        pocetPozretychFilmovChart.getData().clear();
        pocetPozretychFilmovChart.setTitle("Počet pozretých filmov\n v jednotlivých mesiacoch");
        yFilmy.setAutoRanging(false);
        yFilmy.setLowerBound(0);
        yFilmy.setTickUnit(1);
        yFilmy.setMinorTickVisible(false);
        pocetPozretychFilmovChart.setLegendVisible(false);

        XYChart.Series<String, Number> series1 = new XYChart.Series();
        series1.setName("Rok " + vyberRokComboBox.getValue());
        int maximum = 0;
        for (String mesiac : mapaFilmov.keySet()) {
            series1.getData().add(new XYChart.Data(mesiac, mapaFilmov.get(mesiac)));
            maximum = Math.max(maximum, mapaFilmov.get(mesiac));
        }
        yFilmy.setUpperBound(maximum + 1);
        pocetPozretychFilmovChart.getData().add(series1);
    }

    private void pocetPozretychMinut() {
        Map<String, Integer> mapaMinut = statistikaService.vytvorMapuMinut(videneFilmyPouzivatela, vyberRokComboBox.getValue());

        pocetPozretychMinutChart.getData().clear();
        pocetPozretychMinutChart.setTitle("Minúty strávené pozeraním filmov\n v jednotlivých mesiacoch");
        yMinuty.setAutoRanging(false);
        yMinuty.setLowerBound(0);
        yMinuty.setTickUnit(1);
        yMinuty.setMinorTickVisible(false);
        pocetPozretychMinutChart.setLegendVisible(false);

        XYChart.Series<String, Number> series1 = new XYChart.Series();
        series1.setName("Rok " + vyberRokComboBox.getValue());
        int maximum = 0;
        for (String mesiac : mapaMinut.keySet()) {
            series1.getData().add(new XYChart.Data(mesiac, mapaMinut.get(mesiac)));
            maximum = Math.max(maximum, mapaMinut.get(mesiac));
        }
        yMinuty.setUpperBound(maximum + 1);
        pocetPozretychMinutChart.getData().add(series1);
    }

    private void celkovaStatistika() {
        pocetPozretychFilmovLabel.setText("Počet filmov: " + statistikaService.pocetFilmov(videneFilmyPouzivatela, vyberRokComboBox.getValue()));
        pocetMinutLabel.setText("Minúty pozerania: " + statistikaService.pocetMinut(videneFilmyPouzivatela, vyberRokComboBox.getValue()));
    }

    private void zanreGraf() {
        Map<String, Integer> mapaZanrov = statistikaService.vytvorMapuZanrov(videneFilmyPouzivatela, vyberRokComboBox.getValue());

        zanreChart.getData().clear();
        zanreChart.setTitle("Najpozeranejšie žánre");
        zanreChart.setLegendVisible(false);

        for (String zaner : mapaZanrov.keySet()) {
            zanreChart.getData().add(new PieChart.Data(zaner + "\n" + mapaZanrov.get(zaner), mapaZanrov.get(zaner)));
        }
    }

    private void krajinyGraf() {
        Map<String, Integer> mapaKrajin = statistikaService.vytvorMapuKrajin(videneFilmyPouzivatela, vyberRokComboBox.getValue());

        krajinyChart.getData().clear();
        krajinyChart.setTitle("Najobľúbenejšie krajiny pôvodu filmov");
        krajinyChart.setLegendVisible(false);

        for (String krajina : mapaKrajin.keySet()) {
            krajinyChart.getData().add(new PieChart.Data(krajina + "\n"+ mapaKrajin.get(krajina), mapaKrajin.get(krajina)));
        }
    }

    private void pocetPozretychZUlozenychFilmov() {
        filmyChart.getData().clear();
        filmyChart.setTitle("Počet videných filmov zo zoznamov za celú dobu používania aplikácie");
        filmyChart.setLegendVisible(false);

        List<Film> filmyZoZoznamov = filmDao.najdiVsetkyFilmyUlozeneVZoznamochPouzivatela(Auth.INSTANCE.getAktualnyPouzivatel().getId());
        filmyChart.getData().add(new PieChart.Data("videné \n" + statistikaService.pocetVidenychFilmovZoZoznamov(filmyZoZoznamov, videneFilmyPouzivatela),
                statistikaService.pocetVidenychFilmovZoZoznamov(filmyZoZoznamov, videneFilmyPouzivatela)));

        filmyChart.getData().add(new PieChart.Data("zatiaľ nevidené \n" + statistikaService.pocetNevidenychFilmovZoZoznamov(filmyZoZoznamov, videneFilmyPouzivatela),
                statistikaService.pocetNevidenychFilmovZoZoznamov(filmyZoZoznamov, videneFilmyPouzivatela)));
    }

    @FXML
    void initialize() {
        statistikaButton.setDisable(true);
        videneFilmyPouzivatela = videnyFilmDao.findVideneFilmyPouzivatela(Auth.INSTANCE.getAktualnyPouzivatel().getId());

        if (videneFilmyPouzivatela.isEmpty()) {
            Label hlaska = new Label("Zatial nemas pozrete filmy. Pozri si nieco a uvidis aj statistiku :D");
            statistikaVBox.getChildren().clear();
            statistikaVBox.getChildren().add(hlaska);
            vyberRokComboBox.setVisible(false);
            dodatok.setVisible(false);
            return;
        }

        vyberRokComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Integer rok) {
                if (rok == null) {
                    return "";
                }
                return rok + "";
            }

            @Override
            public Integer fromString(String s) {
                for (Integer rok : vyberRokComboBox.getItems()) {
                    if ((rok + "").equals(s)) {
                        return rok;
                    }
                }
                return null;
            }
        });

        List<Integer> roky = new ArrayList<>();
        for (VidenyFilm vf : videneFilmyPouzivatela) {
            var rok = vf.getDatumPozretia().getYear();
            if (!roky.contains(rok)) {
                roky.add(rok);
            }
        }
        Collections.sort(roky);

        vyberRokComboBox.getItems().addAll(roky);
        vyberRokComboBox.setValue(roky.getLast());

        zobrazStatistiku();
    }
}
