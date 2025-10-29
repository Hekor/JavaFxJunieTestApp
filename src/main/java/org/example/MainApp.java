package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        // Build UI in code-first mode (no FXML)
        Label title = new Label("JavaFX + Gradle (JDK 24)");
        Button btn = new Button("Click me");
        Label status = new Label("Ready");

        btn.setOnAction(e -> status.setText("Button clicked at " + java.time.LocalTime.now()));

        BorderPane root = new BorderPane();
        root.setTop(title);
        root.setCenter(btn);
        root.setBottom(status);

        Scene scene = new Scene(root, 480, 320);
        stage.setTitle("Main Window");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
