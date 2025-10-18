package JotUp;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginFormController {

    public TextField confirmPassword;
    public TextField password;
    public TextField username;
    public Label errorMessage;

    public void handleCancel(ActionEvent event)throws IOException {
        OpenJottings(event);
    }

    public void handleSave(ActionEvent event)throws IOException {
        if(username.getText().isBlank()){
            errorMessage.setText("Username can't be left empty!");
            username.requestFocus();
        }else if(password.getText().isBlank()){
            errorMessage.setText("This password can't be left empty!");
            password.requestFocus();
        }else if(confirmPassword.getText().isBlank()){
            errorMessage.setText("Retype your password to continue.");
            confirmPassword.requestFocus();
        }else{
            String pword = password.getText();
            String confirmPWord = confirmPassword.getText();
            if(pword.equals(confirmPWord)){
                Jotup.UserName = username.getText();
                Jotup.UserPassword = pword;
                OpenJottings(event);
            }else{
               errorMessage.setText("Password doesn't match");
            }
        }
    }

    private void OpenJottings(ActionEvent event)throws IOException{
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Jotup.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Login");
        stage.setScene(scene);
        Image icon = new Image("JotUp/pen and jotter.jpeg");
        stage.getIcons().add(icon);
        stage.show();
    }
}
