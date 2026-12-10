package Launcher;

import fr.brouillard.oss.cssfx.CSSFX;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class Launcher extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/Vista/VentanaPrincipal.fxml")
        );

        Scene scene = new Scene(loader.load());
        CSSFX.start();
        stage.setTitle("GSAcad");
        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();
    }
}










