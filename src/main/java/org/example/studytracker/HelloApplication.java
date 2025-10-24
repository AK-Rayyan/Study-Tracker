package org.example.studytracker;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.example.studytracker.Database.Database;

import java.io.IOException;

public class HelloApplication extends Application {

    private static Pane pane = new Pane();

    @Override
    public void start(Stage stage) throws IOException {


        Database.getInstance();
        Scene scene = new Scene(pane, 1024, 768);
        stage.setTitle("Lobby");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}