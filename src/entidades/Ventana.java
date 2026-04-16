package entidades;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Ventana extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Scene scene = new Scene(
                FXMLLoader.load(getClass().getResource("/entidades/Calculadora.fxml"))
        );

        stage.setTitle("Calculadora");
        stage.setScene(scene);
        stage.show();
    }
}