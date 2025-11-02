package org.example.studytracker;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.example.studytracker.Controllers.LoginController;
import org.example.studytracker.Database.Database;
import org.example.studytracker.Scenes.SignUpScene;
import org.example.studytracker.Panes.Login;

import java.io.IOException;

public class HelloApplication extends Application {

    private static Pane pane = new Pane();
    private static final Button signUp = new Button("Sign Up");
    private Login login = new Login();
    private LoginController loginController = new LoginController(login);

    @Override
    public void start(Stage stage) throws IOException {


        signUp.setOnAction(e -> {
            stage.setScene(new SignUpScene());
        });

        pane.getChildren().add(signUp);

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