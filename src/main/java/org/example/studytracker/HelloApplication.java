package org.example.studytracker;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.studytracker.Database.Database;
import org.example.studytracker.Helpers.ControlCenter;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Panes.HomePane;
import org.example.studytracker.Panes.Login;

import java.io.IOException;

public class HelloApplication extends Application {

    public static Stage mainStage;
//    public static User user;

    @Override
    public void start(Stage stage) throws IOException {

        mainStage = stage;

       try {
           Login login = new Login();
           Database.getInstance();

//           CategoryTable categoryTable = new CategoryTable();
//           ArrayList<Category> catList = categoryTable.getAllCategories();
//           for (Category cats : catList) {
//               System.out.println(cats.getCatId() + " " + cats.getCatName());
//               System.out.println("\n Next \n");
//           }

           Scene scene = new Scene(login, 1024, 768);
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