
package com.orbit.launcher;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MainApp extends Application {

    private VBox content;
private String selectedVersion = "1.20.1";
    private Button menuButton(String name) {
        Button button = new Button(name);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setPrefHeight(45);
        button.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #B8C2D6;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 10 15;"
        );
        button.setOnAction(e -> showPage(name));
        return button;
    }

    private void showPage(String page)
 ComboBox<String> versionBox = new ComboBox<>();

versionBox.getItems().addAll(
    "1.20.1",
    "1.21.1",
    "1.21.4",
    "1.21.11"
);

versionBox.setValue(selectedVersion);

versionBox.setOnAction(e ->
    selectedVersion = versionBox.getValue()
);

content.getChildren().add(versionBox);
        content.getChildren().clear();

        Label title = new Label(page);
        title.setFont(Font.font("Arial", 30));
        title.setTextFill(Color.WHITE);

        Label description = new Label(
            "Welcome to ORBIT " + page
        );
        description.setTextFill(Color.web("#8994A8"));

        content.getChildren().addAll(title, description);
    }

    @Override
    public void start(Stage stage) {

        Label logo = new Label("ORBIT");
        logo.setFont(Font.font("Arial", 30));
        logo.setTextFill(Color.WHITE);

        VBox sidebar = new VBox(12);
        sidebar.setPadding(new Insets(25));
        sidebar.setPrefWidth(210);
        sidebar.setStyle("-fx-background-color: #151D2D;");

        sidebar.getChildren().addAll(
            logo,
            menuButton("Home"),
            menuButton("Versions"),
            menuButton("Mods"),
            menuButton("Modpacks"),
            menuButton("Settings")
        );

        content = new VBox(20);
        content.setPadding(new Insets(40));
        content.setAlignment(Pos.TOP_LEFT);

        showPage("Home");

        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(content);
        root.setStyle("-fx-background-color: #101522;");

        Scene scene = new Scene(root, 1000, 650);

        stage.setTitle("ORBIT Launcher");
        stage.setMinWidth(750);
        stage.setMinHeight(500);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
