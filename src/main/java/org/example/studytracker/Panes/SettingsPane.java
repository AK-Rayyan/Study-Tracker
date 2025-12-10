package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.Helpers.ControlCenter;
import org.example.studytracker.NavBar;
import org.example.studytracker.Helpers.SessionManager;

public class SettingsPane extends BorderPane {

    public SettingsPane() {


        VBox sidebar = new VBox(50);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(150);
        sidebar.setStyle("-fx-background-color: grey;");

        Button btnSounds = new Button("Sounds");
        btnSounds.setPrefSize(150,35);
        Button btnUserInfo = new Button("User Info");
        btnUserInfo.setPrefSize(150,35);
        Button btnThemes = new Button("Themes");
        btnThemes.setPrefSize(150,35);
        Button btnPreferences = new Button("Preferences");
        btnPreferences.setPrefSize(150,35);
        Button btnLogout = new Button("Logout");
        btnLogout.setPrefSize(150,35);


        //control center
        ControlCenter controlCenter = new ControlCenter();



        sidebar.getChildren().addAll(
                controlCenter,
                btnUserInfo,
                btnLogout
        );
//        controlCenter.setPadding(new Insets(0,0,275,0));
        sidebar.setAlignment(Pos.TOP_CENTER);

        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        content.setPrefWidth(400);

        Label placeholder = new Label("Select a setting from the right.");
        content.getChildren().add(placeholder);

        // Button actions
        btnUserInfo.setOnAction(e -> setContent(content, new UserInfoSettings(controlCenter)));
        btnLogout.setOnMouseClicked(e -> SessionManager.logout());

        // Add sidebar + content
        content.setPadding(new Insets(100,0,0,0));
        content.setAlignment(Pos.TOP_CENTER);
        setCenter(content);
        setRight(sidebar);

        //nav bar
        NavBar navBar = new NavBar();
        this.setLeft(navBar);
        navBar.setAlignment(Pos.TOP_LEFT);

        this.getStylesheets().add("styles.css");
    }

    private void setContent(VBox content, Node node) {
        content.getChildren().clear();
        content.getChildren().add(node);
    }
}
