package org.example.studytracker;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.studytracker.Panes.Login;
import org.example.studytracker.Scenes.HomePageScene;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        Login loginPane = new Login(stage);
        Scene loginScene = new Scene(loginPane, 1024, 768);

        stage.setScene(loginScene);
        stage.setTitle("Login");
        stage.show();

        loginPane.getLoginButton().setOnAction(e -> {
            HomePageScene home = new HomePageScene();
            Scene homeScene = home.getScene(stage);
            stage.setScene(homeScene);
            stage.setTitle("Home Page");
        });
    }

    public static void main(String[] args) {
        launch();
    }
}
