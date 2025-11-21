package org.example.studytracker;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.studytracker.Database.Database;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Panes.CategoriesPane;
import org.example.studytracker.Panes.Login;
import org.example.studytracker.Tables.UserTable;

import java.io.IOException;

public class HelloApplication extends Application {

    public static Stage mainStage;
    public static CategoriesPane cat = new CategoriesPane();

    @Override
    public void start(Stage stage) throws IOException {

        mainStage = stage;

       try {

           Login login = new Login();

           Database.getInstance();

           Scene scene = new Scene(cat, 1024, 768);
           mainStage.setTitle("Lobby");
           mainStage.setFullScreen(true);
           mainStage.setScene(scene);
           mainStage.show();

       } catch (Exception e) {
           e.printStackTrace();
       }
    }

    public static void main(String[] args) {
        launch();
    }
}