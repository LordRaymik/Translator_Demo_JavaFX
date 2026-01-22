package edu.bsu.cs;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class UI extends Application {

    private final Button translateButton = new Button("Translate");
    private final TextField inputField = new TextField();
    private final TextField outputField = new TextField();
    private final ComboBox<String> translatorSelector = new ComboBox<>();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Translator");
        primaryStage.setScene(new Scene(createRoot()));
        primaryStage.sizeToScene();
        primaryStage.show();
    }

    private Pane createRoot() {
        VBox root = new VBox();
        root.getChildren().addAll(
                new Label("Input: "),
                inputField,
                translatorSelector,
                translateButton,
                new Label("Output: "),
                outputField
            );
        return root;
    }
}