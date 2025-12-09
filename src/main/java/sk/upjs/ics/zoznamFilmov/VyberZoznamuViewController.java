package sk.upjs.ics.zoznamFilmov;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.kordamp.ikonli.bootstrapicons.BootstrapIcons;
import org.kordamp.ikonli.javafx.FontIcon;
import sk.upjs.ics.Factory;
import sk.upjs.ics.film.NovyFilmViewController;
import sk.upjs.ics.security.Auth;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class VyberZoznamuViewController {

    private final ZoznamFilmovDao zoznamFilmovDao = Factory.INSTANCE.getZoznamFilmovDao();

    @FXML
    private Button spatButton;

    @FXML
    private VBox zoznamVBox;

    @FXML
    void spatActionButton(ActionEvent event) {
        spatButton.getScene().getWindow().hide();
    }

    private final VyberZoznamuViewModel model = new VyberZoznamuViewModel();

    private void vymazanieZoznamu(Long idZoznamu){
        zoznamFilmovDao.vymazZoznam(idZoznamu);
    }

    @FXML
    void initialize(){
        this.model.nacitaj();
        List<ZoznamFilmov> zoznamy = zoznamFilmovDao.findAllByPouzivatelId(Auth.INSTANCE.getAktualnyPouzivatel().getId());

        if(zoznamy.isEmpty()){
            var label = new Label("Pouzivatel zatial nema ziadne zoznamy na zobrazenie");
            zoznamVBox.getChildren().add(label);
        }else {
            for (var zoznam : zoznamy) {
                var riadok = new HBox(10);

                var checkBox = new CheckBox(zoznam.getNazov());
                var property = model.zobrazeneZoznamy(zoznam);
                checkBox.selectedProperty().bindBidirectional(property);

                checkBox.selectedProperty().addListener((obs, oldVal, newVal) -> {
                    if (newVal && !oldVal) {
                        property.set(true);
                        zoznamFilmovDao.zobrazenieZoznamu(1,zoznam.getId());
                    }
                    if (!newVal && oldVal){
                        property.set(false);
                        zoznamFilmovDao.zobrazenieZoznamu(0,zoznam.getId());
                    }
                });

                var vymaz = new Button();
                vymaz.setGraphic(FontIcon.of(BootstrapIcons.TRASH));
                vymaz.setOnAction(event -> {Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Vymazanie");
                    alert.setHeaderText("Naozaj chcete vymazať?");

                    Optional<ButtonType> result = alert.showAndWait();

                    if (result.isPresent() && result.get() == ButtonType.OK) {
                        vymazanieZoznamu(zoznam.getId());
                        zoznamVBox.getChildren().remove(riadok);
                    }});

                riadok.getChildren().addAll(checkBox,vymaz);
                zoznamVBox.getChildren().add(riadok);
            }
        }
    }
}
