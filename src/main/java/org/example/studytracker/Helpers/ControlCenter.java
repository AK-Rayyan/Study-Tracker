package org.example.studytracker.Helpers;

import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class ControlCenter extends StackPane {

    public ControlCenter() {
        Button logOut = new Button("Log out");
        ImageView settings = new ImageView(new Image("settings.jpg"));
        ImageView userImage = new ImageView(new Image("user.png"));

        userImage.setFitHeight(75);
        userImage.setFitWidth(75);
        settings.setFitHeight(37.5);
        settings.setFitWidth(37.5);

        HBox dropdown = new HBox(10,settings, logOut);
        dropdown.setVisible(false);
        dropdown.setAlignment(Pos.BOTTOM_CENTER);

        // Overlay behavior
        this.getChildren().addAll(userImage, dropdown);
        StackPane.setAlignment(dropdown, Pos.BOTTOM_CENTER);

        // Hover logic
        this.setOnMouseEntered(e -> dropdown.setVisible(true));
        this.setOnMouseExited(e -> {
            dropdown.setVisible(false);
        });

        dropdown.setTranslateY(40); // pushes dropdown below the user image


    }
}
