package JotUp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    public Label error;
    @FXML
    private TextField password;
    @FXML
    private TextField userName;


    @FXML
    private void login(ActionEvent event)throws IOException {
        if(userName.getText().equals(Jotup.UserName) && password.getText().equals(Jotup.UserPassword)){
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Jotup.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setTitle("Jotup");
            stage.setScene(scene);
            Image icon = new Image("JotUp/pen and jotter.jpeg");
            stage.getIcons().clear();
            stage.getIcons().add(icon);
            stage.show();
        }else{
            error.setText("Incorrect login detail");
        }
    }


}
