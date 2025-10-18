package JotUp;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class AlertManager {
    public static boolean Inform(String title,String header, String contentText){
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle(title);
        confirm.setHeaderText(header);
        confirm.setContentText(contentText);
        if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            return true;
        }
        return false;
    }

    public static void Warn(String title, String contentText){
        Alert confirm = new Alert(Alert.AlertType.WARNING);
        confirm.setTitle(title);
        confirm.setContentText(contentText);
        confirm.showAndWait();
    }
}
