package bg.nbu.store;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        Label label = new Label("Store Management System - JavaFX works!");
        StackPane root = new StackPane(label);

        Scene scene = new Scene(root, 520, 260);
        stage.setTitle("StoreManagementSystem");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
