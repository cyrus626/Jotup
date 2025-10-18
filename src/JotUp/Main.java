package JotUp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application{
    public static void main(String[] args){
        launch();
        FileManager.Save();
    }

    @Override
    public void start(Stage stage)throws IOException {
        FXMLLoader loader;
        if(FileManager.GetPasswordStatus()){
            loader = new FXMLLoader(getClass().getResource("Login.fxml"));
        }else{
            loader = new FXMLLoader(getClass().getResource("Jotup.fxml"));
        }
        Scene scene = new Scene(loader.load());
        stage.setTitle("Login");
        stage.setScene(scene);
        Image icon = new Image("JotUp/pen and jotter.jpeg");
        stage.getIcons().add(icon);
        stage.show();
    }
}
