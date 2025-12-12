package sk.upjs.ics.security;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.springframework.security.crypto.bcrypt.BCrypt;
import sk.upjs.ics.Factory;
import sk.upjs.ics.pouzivatel.PouzivatelDao;
import sk.upjs.ics.videnyFilm.VidenyFilmDao;

import javax.naming.AuthenticationException;

public class LoginViewController {

    private final AuthDao authDao = Factory.INSTANCE.getAuthDao();
    private final PouzivatelDao pouzivatelDao = Factory.INSTANCE.getPouzivatelDao();
    private final VidenyFilmDao videnyFilmDao = Factory.INSTANCE.getVidenyFilmDao();


    @FXML
    private PasswordField hesloPasswordField;

    @FXML
    private Label nespravneHesloLabel;

    @FXML
    private CheckBox novyPouzivatelCheckbox;

    @FXML
    private Button prihlasenieButton;

    @FXML
    private TextField usernameTextField;

    @FXML
    void novyPouzivatelActionCheckbox(ActionEvent event) {

    }

    @FXML
    void prihlasenieActionButton(ActionEvent event) {
        if(novyPouzivatelCheckbox.isSelected()){
            AktualnyPouzivatel aktualnyPouzivatel;
            try {
                aktualnyPouzivatel = authDao.authenticateUsername(usernameTextField.getText());
            } catch (AuthenticationException e) {
                nespravneHesloLabel.setText(e.getMessage());
                return;
            }

            var najvacsieId = pouzivatelDao.vyberNajvacsieId();
            if(najvacsieId!=null){
                aktualnyPouzivatel.setId(najvacsieId+1);
            } else{
                aktualnyPouzivatel.setId(1L);
            }
            var username = usernameTextField.getText();
            if(username.length() < 4){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Chyba");
                alert.setHeaderText("Username musi mat aspon 4 znaky!");
                alert.showAndWait();
                usernameTextField.setText("");
                hesloPasswordField.setText("");
                return;
            }
            aktualnyPouzivatel.setUsername(username);

            var aktualnyPouzivatelSHeslom = new AktualnyPouzivatelSHeslom();
            aktualnyPouzivatelSHeslom.setAktualnyPouzivatel(aktualnyPouzivatel);
            var heslo = hesloPasswordField.getText();
            if(heslo.length() < 6){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Chyba");
                alert.setHeaderText("Heslo je prilis kratke!");
                alert.showAndWait();
                hesloPasswordField.setText("");
                return;
            }
            var salt = BCrypt.gensalt();
            var hesloSHashom = BCrypt.hashpw(heslo,salt);
            aktualnyPouzivatelSHeslom.setHeslo(heslo);
            pouzivatelDao.vytvorPouzivatela(aktualnyPouzivatel.getId(), aktualnyPouzivatel.getUsername(), hesloSHashom);

            Auth.INSTANCE.setAktualnyPouzivatel(aktualnyPouzivatel);
            nespravneHesloLabel.getScene().getWindow().hide();

        }else {
            var username = usernameTextField.getText();
            var heslo = hesloPasswordField.getText();

            AktualnyPouzivatel aktualnyPouzivatel;
            try {
                aktualnyPouzivatel = authDao.authenticate(username, heslo);
            } catch (AuthenticationException e) {
                nespravneHesloLabel.setText(e.getMessage());
                hesloPasswordField.setText("");

                return;
            }

            Auth.INSTANCE.setAktualnyPouzivatel(aktualnyPouzivatel);

            nespravneHesloLabel.getScene().getWindow().hide();
        }
    }

}
