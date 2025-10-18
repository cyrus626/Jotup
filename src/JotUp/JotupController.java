package JotUp;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class JotupController {

    @FXML
    private Label dateInput;
    @FXML
    private TextField documentTitle;
    @FXML
    private ListView<Jotup> documentList;
    @FXML
    private TextArea documentContent;
    @FXML
    private VBox jotupInterface;

    @FXML
    public void ShowAvailableJottings(){
        // TODO An issue can view contents from previously saved file.
        if((Jotup.Jottings != null)){
            documentList.getItems().clear();
            for(Jotup jotup : Jotup.Jottings){
                documentList.getItems().add(jotup);
            }
        }
    }
    public void initialize(){
        dateInput.setText(LocalDate.now().toString());
        FileManager.ReadFile();
        ShowAvailableJottings();
        documentList.setCellFactory(listView -> new ListCell<>(){
            @Override
            protected void updateItem(Jotup jotup, boolean empty){
                super.updateItem(jotup, empty);
                if(empty || jotup == null){
                    setText(null);
                }else{
                    // Default listDisplay
                    setText(jotup.GetInfo());
                }
            }
        });

        documentList.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
            if (selected != null) {
                documentTitle.setText(selected.getTitle());
                documentContent.setText(selected.getContent());
                documentTitle.editableProperty().set(true);
                documentContent.editableProperty().set(true);
            }
        });
    }

    private Stage stage(){
        return (Stage) jotupInterface.getScene().getWindow();
    }
    @FXML
    private void saveDocument() {
        if(documentTitle.getText().isBlank()){
            documentTitle.requestFocus();
        }else if(documentContent.getText().isBlank()){
            documentContent.requestFocus();
        }else if(documentTitle.getText().equals("About jotup")){
            AlertManager.Warn("Saving about?", "Can't save a default file");
        }else{

            String title = documentTitle.getText();
            String content = documentContent.getText();
            String dateSaved = LocalDate.now().toString();
            Jotup note = Jotup.GetOne(title);
            if ( note != null) {
                // If note exist, update.
                if(AlertManager.Inform("Update info", title + " exist", "Do you want to update?")){
                    int indexOfNote = Jotup.Jottings.indexOf(note);
                    note.setContent(content);
                    Jotup.Jottings.set(indexOfNote, note);
                }
            }else{
                // if note doesn't exist, create new.
                if(AlertManager.Inform("Saving jotting", null,"Do you want to save " + title + "?")){
                    Jotup jotup = new Jotup(title, content, dateSaved);
                    Jotup.Jottings.add(jotup);
                }
            }

            ShowAvailableJottings();
        }
    }

    @FXML
    private void lockDocument() throws IOException {
        // Enters user's name and password
        Stage  stage = stage();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("LoginForm.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Sign up");
        stage.setScene(scene);
        Image icon = new Image("JotUp/login.png");
        stage.getIcons().clear();
        stage.getIcons().add(icon);
        stage.show();
    }

    @FXML
    private void newDocument() {
        documentTitle.clear();
        documentContent.clear();
        documentContent.editableProperty().set(true);
        documentTitle.editableProperty().set(true);
    }

    @FXML
    private void showHelp() {
        documentTitle.setText("About jotup");
        String builder = "Jotup is an application designed to take notes during classes.\n"+
                "The following are shortcuts used in this app.\n"+
                "1. To save a file: cntrl + s\n" +
                "2. To delete a file: cntrl + delete\n" +
                "3. To create a new document: cntrl + n\n" +
                "4. To keep the app locked out: cntrl + l\n " +
                "Note: When when password is set you will have to login to access document." +
                "Make sure you use password that you can remember.\n" +
                "If password is lost contact admin to recover password.\n";


        documentContent.setText(builder);
        documentTitle.editableProperty().set(false);
        documentContent.editableProperty().set(false);
    }

    @FXML
    private void deleteDocument() {
        Jotup oneItem = documentList.getSelectionModel().getSelectedItem();
        Jotup.Jottings.remove(oneItem);
        ShowAvailableJottings();
    }

    @FXML
    private void closeApp() {
        stage().close();
    }
}
