package org.example.studytracker;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.studytracker.Controllers.LoginController;
import org.example.studytracker.Database.Database;
import org.example.studytracker.Panes.Login;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        Login login = new Login(stage);
        LoginController loginController = new LoginController(login);

        Database.getInstance();
        Scene scene = new Scene(login, 1024, 768);
        stage.setTitle("Lobby");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}