package org.example.studytracker.Panes;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Scenes.HomeScene;
import org.example.studytracker.Scenes.TasksScene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import org.example.studytracker.Helpers.ControlCenter;
import org.example.studytracker.Helpers.NavBar;

public class HomePane extends BorderPane {

    public HomePane() {
        // Center content
        setCenter(new Label("Home"));

        // Navigation bar (left side)
        NavBar navBar = new NavBar();
        setLeft(navBar);
        navBar.setVisible(false);

        // Menu icon
        ImageView menu = new ImageView(new Image("menu.png"));
        menu.setFitWidth(35);
        menu.setPreserveRatio(true);
        menu.setPickOnBounds(true);

        // Control center (right side)
        ControlCenter controlCenter = new ControlCenter();

//        HelloApplication.mainStage.setScene(new TasksScene());

        // Top bar layout
        BorderPane topBar = new BorderPane();
        topBar.setPadding(new Insets(10));
        topBar.setLeft(menu);
        topBar.setRight(controlCenter);
        setTop(topBar);

        // Menu toggle action
        menu.setOnMouseClicked(event -> {
            navBar.setVisible(!navBar.isVisible());
        });
    }
}
