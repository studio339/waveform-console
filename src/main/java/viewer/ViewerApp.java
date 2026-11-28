package viewer;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ViewerApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        var loader = new FXMLLoader(ViewerApp.class.getResource("viewer.fxml"));
        stage.setScene(new Scene(loader.load(), 860, 480));
        stage.setTitle("Waveform viewer");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
