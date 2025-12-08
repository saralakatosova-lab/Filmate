package sk.upjs.ics.security;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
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

            aktualnyPouzivatel.setUsername(usernameTextField.getText());

            var aktualnyPouzivatelSHeslom = new AktualnyPouzivatelSHeslom();
            aktualnyPouzivatelSHeslom.setAktualnyPouzivatel(aktualnyPouzivatel);
            var salt = BCrypt.gensalt();
            var heslo = BCrypt.hashpw(hesloPasswordField.getText(),salt);
            aktualnyPouzivatelSHeslom.setHeslo(heslo);
            pouzivatelDao.vytvorPouzivatela(aktualnyPouzivatel.getId(), aktualnyPouzivatel.getUsername(), heslo);

            Auth.INSTANCE.setAktualnyPouzivatel(aktualnyPouzivatel);
            Auth.INSTANCE.getAktualnyPouzivatel().setVideneFilmy(videnyFilmDao.findVideneFilmyPouzivatela(aktualnyPouzivatel.getId()));

            nespravneHesloLabel.getScene().getWindow().hide();

        }else {
            var username = usernameTextField.getText();
            var heslo = hesloPasswordField.getText();

            AktualnyPouzivatel aktualnyPouzivatel;
            try {
                aktualnyPouzivatel = authDao.authenticate(username, heslo);
            } catch (AuthenticationException e) {
                nespravneHesloLabel.setText(e.getMessage());
                return;
            }

            Auth.INSTANCE.setAktualnyPouzivatel(aktualnyPouzivatel);
            Auth.INSTANCE.getAktualnyPouzivatel().setVideneFilmy(videnyFilmDao.findVideneFilmyPouzivatela(aktualnyPouzivatel.getId()));

            nespravneHesloLabel.getScene().getWindow().hide();
        }
    }

}
