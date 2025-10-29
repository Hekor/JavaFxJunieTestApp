package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import org.example.text.RichText;
import org.example.text.SpanStyle;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        // Build UI in code-first mode (no FXML)
        Label title = new Label("JavaFX + Gradle (JDK 24)");
        Button btn = new Button("Click me");
        Label status = new Label("Ready");

        btn.setOnAction(e -> status.setText("Button clicked at " + java.time.LocalTime.now()));

        // Demo: RichText with mixed styling
        TextFlow rich = new RichText()
                .append("This is ")
                .append("bold", SpanStyle.create().bold())
                .append(", ")
                .append("italic", SpanStyle.create().italic())
                .append(", ")
                .append("underlined", SpanStyle.create().underline())
                .append(", and in ")
                .append("color", SpanStyle.create().color(Color.DEEPSKYBLUE))
                .append(" with ")
                .append("size", SpanStyle.create().size(20))
                .append(" and ")
                .append("highlight", SpanStyle.create().highlight(Color.web("#2525f7")))
                .append(".")
                .append("\n\n")
                .append("bold italic\n", SpanStyle.create().bold().italic())
                .append("italic underline\n", SpanStyle.ITALIC().underline())
                .append("bold underline\n", SpanStyle.BOLD().underline())
                .append("bold italic underline\n", SpanStyle.BOLD().italic().underline())
                .append("color size\n", SpanStyle.COLOR(Color.DARKCYAN).size(25))
                .append("size highlight\n", SpanStyle.SIZE(20).highlight(Color.web("#246e18")))
                .append("color highlight\n", SpanStyle.COLOR(Color.WHITE).highlight(Color.BLACK))
                .append("color size highlight\n", SpanStyle.COLOR(Color.WHITE).size(10).highlight(Color.BLACK))
                .append("all", SpanStyle.BOLD().italic().underline().color(Color.DARKGRAY).size(20).highlight(Color.ROYALBLUE))
                .build();

        BorderPane root = new BorderPane();
        root.setTop(title);
        VBox centerBox = new VBox(10, rich, btn);
        centerBox.setStyle("-fx-padding: 16;");
        root.setCenter(centerBox);
        root.setBottom(status);

        Scene scene = new Scene(root, 640, 360);
        stage.setTitle("Main Window");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
