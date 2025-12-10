package sk.upjs.ics.spravaZoznamov;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.kordamp.ikonli.bootstrapicons.BootstrapIcons;
import org.kordamp.ikonli.javafx.FontIcon;
import sk.upjs.ics.Factory;
import sk.upjs.ics.security.Auth;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmovDao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VyberZoznamuViewController {

    private final ZoznamFilmovDao zoznamFilmovDao = Factory.INSTANCE.getZoznamFilmovDao();
    private final SpravaZoznamovDao spravaZoznamovDao = Factory.INSTANCE.getSpravaZoznamovDao();

    @FXML
    private Button spatButton;

    @FXML
    private VBox zoznamVBox;

    @FXML
    void spatActionButton(ActionEvent event) {
        spatButton.getScene().getWindow().hide();
    }

    private final VyberZoznamuViewModel model = new VyberZoznamuViewModel();

    @FXML
    void initialize(){
        this.model.nacitaj();
        List<SpravaZoznamov> spravaZoznamov = spravaZoznamovDao.findAllByPouzivatelId(Auth.INSTANCE.getAktualnyPouzivatel().getId());
        List<ZoznamFilmov> zoznamy = new ArrayList<>();
        for(var sz : spravaZoznamov){
            zoznamy.add(zoznamFilmovDao.najdiPodlaId(sz.getZoznamId()));
        }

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
                        spravaZoznamovDao.zobrazenieZoznamu(1,zoznam.getId());
                    }
                    if (!newVal && oldVal){
                        property.set(false);
                        spravaZoznamovDao.zobrazenieZoznamu(0,zoznam.getId());
                    }
                });

                var vymaz = new Button();
                vymaz.setGraphic(FontIcon.of(BootstrapIcons.TRASH));
                vymaz.setOnAction(event -> {Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Vymazanie");
                    alert.setHeaderText("Naozaj chcete vymazať?");

                    Optional<ButtonType> result = alert.showAndWait();

                    if (result.isPresent() && result.get() == ButtonType.OK) {
                        SpravaZoznamov sz = spravaZoznamovDao.najdiZoznamNaSpravu(zoznam.getId(), Auth.INSTANCE.getAktualnyPouzivatel().getId());
                        if(sz.isVlastnik()){
                            Alert alert1 = new Alert(Alert.AlertType.CONFIRMATION);
                            alert1.setTitle("Vymazanie");
                            alert1.setHeaderText("Vymazat vsetkym?");
                            Optional<ButtonType> result1 = alert1.showAndWait();
                            if (result1.isPresent() && result1.get() == ButtonType.OK) {
                                spravaZoznamovDao.vymazZoznamVsetkymPouzivatelom(zoznam.getId());
                            }else{
                                spravaZoznamovDao.vymazZoznamPouzivatelovi(sz.getId());
                            }
                        }else{
                            spravaZoznamovDao.vymazZoznamPouzivatelovi(sz.getId());
                        }
                        zoznamVBox.getChildren().remove(riadok);
                    }});

                riadok.getChildren().addAll(checkBox,vymaz);
                zoznamVBox.getChildren().add(riadok);
            }
        }
    }
}
