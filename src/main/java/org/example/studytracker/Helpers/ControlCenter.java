package org.example.studytracker.Helpers;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.Panes.Login;
import org.example.studytracker.Scenes.SettingsScene;
import org.example.studytracker.Scenes.TasksScene;

public class ControlCenter extends StackPane {

    private Text username = new Text("");

    public ControlCenter() {


        Button logOut = new Button("Log out");
        ImageView settings = new ImageView(new Image("settings.jpg"));
        ImageView userImage = new ImageView(new Image("user.png"));
        username.setText("Welcome, " + SessionManager.getCurrentUser().getUsername() + "!");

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
        logOut.setOnMouseClicked(e -> SessionManager.logout());
        settings.setOnMouseClicked(e -> {
            HelloApplication.mainStage.setScene(new SettingsScene());

        });

        dropdown.setTranslateY(135); // pushes dropdown below the user image
        dropdown.setAlignment(Pos.TOP_CENTER);


    }
    public void refreshUsername() {
        username.setText("Welcome, " + SessionManager.getCurrentUser().getUsername() + "!");
    }

}
