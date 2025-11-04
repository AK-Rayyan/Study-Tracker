package org.example.studytracker.Panes;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import org.example.studytracker.Helpers.NavBar;

public class HomePane extends BorderPane {

    public HomePane() {

        setCenter(new Label("Home"));


        //nav bar
        NavBar navBar = new NavBar();
        this.setLeft(navBar);
        navBar.setVisible(false);

        //nav bar button
        ImageView menu = new ImageView(new Image("menu.png"));
        menu.setFitWidth(45);
        menu.setPreserveRatio(true);
        menu.setPickOnBounds(true);
        this.setTop(menu);
        menu.setOnMouseClicked(event -> {
            navBar.setVisible(!navBar.isVisible());
        });
    }

}
