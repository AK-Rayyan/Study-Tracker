package org.example.studytracker.Helpers;

import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.util.Duration;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.Panes.Login;

public class ControlCenter extends StackPane {

    public ControlCenter() {


        Button logOut = new Button("Log out");
        ImageView settings = new ImageView(new Image("settings.jpg"));
        ImageView userImage = new ImageView(new Image("user.png"));
        Text username = new Text("Welcome, " + SessionManager.getCurrentUser().getUsername() + "!") {
        };

        userImage.setFitWidth(112);
        userImage.setPreserveRatio(true);
        username.maxWidth(60);
        VBox userVbox = new VBox(userImage, username);

        settings.setFitHeight(37.5);
        settings.setFitWidth(37.5);

        HBox dropdown = new HBox(10,settings, logOut);
        dropdown.setVisible(false);
        dropdown.setAlignment(Pos.BOTTOM_CENTER);

        // Overlay behavior
        this.getChildren().addAll(userVbox, dropdown);
        StackPane.setAlignment(dropdown, Pos.BOTTOM_CENTER);

        // Hover logic
        this.setOnMouseEntered(e -> dropdown.setVisible(true));
        this.setOnMouseExited(e -> {
            dropdown.setVisible(false);
        });
        logOut.setOnMouseClicked(e -> {
            SessionManager.logout();
            if (!SessionManager.isLoggedIn()) {
                HelloApplication.mainStage.setScene(new Scene(new Login(),1024, 768));
            }
        });

        dropdown.setTranslateY(40); // pushes dropdown below the user image


    }
}
