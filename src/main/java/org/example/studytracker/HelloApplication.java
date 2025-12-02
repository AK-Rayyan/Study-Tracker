package org.example.studytracker;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.studytracker.Database.Database;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Panes.Login;
import org.example.studytracker.Panes.SettingsPane;
import org.example.studytracker.Panes.TasksPane;

import java.io.IOException;
import java.util.Scanner;

public class HelloApplication extends Application {

    public static Stage mainStage;
    public static Login login = new Login();

//    public static User user;

    @Override
    public void start(Stage stage) throws IOException {

        mainStage = stage;

       try {
           Database.getInstance();

           Scene scene = new Scene(login, 1024, 768);

           mainStage.setTitle("Lobby");
           mainStage.setFullScreen(false);
           mainStage.setScene(scene);
           mainStage.getScene().getStylesheets().add("styles.css");
           mainStage.show();

       } catch (Exception e) {
           e.printStackTrace();
       }
    }

    public static void main(String[] args) {
        launch();
    }
}