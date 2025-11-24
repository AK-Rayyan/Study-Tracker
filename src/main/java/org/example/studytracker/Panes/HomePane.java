package org.example.studytracker.Panes;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Scenes.HomeScene;
import org.example.studytracker.Scenes.TasksScene;

public class HomePane extends BorderPane {

    Button button = new Button("Tasks");


    public HomePane() {

        setCenter(button);

        button.setOnAction(e -> {
            HelloApplication.mainStage.setScene(new TasksScene());
        });

    }

}
