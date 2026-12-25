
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

    @Override
    public void start(Stage stage) {

        Label logo = new Label("ORBIT");
        logo.setFont(Font.font("Arial", 32));
        logo.setTextFill(Color.WHITE);

        Label subtitle = new Label("MINECRAFT LAUNCHER");
        subtitle.setTextFill(Color.web("#8994A8"));

        VBox header = new VBox(5, logo, subtitle);
        header.setAlignment(Pos.CENTER_LEFT);

        Label welcome = new Label("Welcome to ORBIT");
        welcome.setFont(Font.font("Arial", 27));
        welcome.setTextFill(Color.WHITE);

        Label description = new Label(
            "Your Minecraft journey starts here."
        );
        description.setTextFill(Color.LIGHTGRAY);

        Button play = new Button("PLAY MINECRAFT");
        play.setPrefSize(220, 48);
        play.setStyle(
            "-fx-background-color: #3478F6;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 15px;" +
            "-fx-background-radius: 10px;"
        );

        Label version = new Label("Version: Not selected");
        version.setTextFill(Color.web("#8994A8"));

        VBox content = new VBox(
            18, welcome, description, play, version
        );
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(30));

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(content);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #101522;");

        Scene scene = new Scene(root, 950, 600);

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
