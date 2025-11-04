package org.example.studytracker;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.studytracker.Controllers.LoginController;
import org.example.studytracker.DAOs.UserDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Panes.Login;
import org.example.studytracker.Tables.UserTable;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

       try {

           Login login = new Login(stage);
           LoginController loginController = new LoginController(login);

           Database.getInstance();

           UserTable userInfo = new UserTable();
           User user = userInfo.getUser(1);

           System.out.println(user.getUsername());

           Scene scene = new Scene(login, 1024, 768);
           stage.setTitle("Lobby");
           stage.setScene(scene);
           stage.show();

       } catch (Exception e) {
           e.printStackTrace();
       }
    }

    public static void main(String[] args) {
        launch();
    }
}