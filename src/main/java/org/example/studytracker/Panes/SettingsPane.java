package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.Helpers.SessionManager;

public class SettingsPane extends BorderPane {

    public SettingsPane() {

        // === Sidebar ===
        VBox sidebar = new VBox(10);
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


        sidebar.getChildren().addAll(
                btnSounds,
                btnUserInfo,
                btnThemes,
                btnPreferences,
                btnLogout
        );
        sidebar.setAlignment(Pos.CENTER);
        sidebar.setSpacing(100);

        // === Content Area ===
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        content.setStyle("-fx-background-color: #FFFFFF;");
        content.setPrefWidth(400);

        Label placeholder = new Label("Select a setting from the right.");
        placeholder.setStyle("-fx-font-size: 20px;");
        content.getChildren().add(placeholder);

        // Button actions
        btnSounds.setOnAction(e -> setContent(content, "Sound Settings"));
        btnUserInfo.setOnAction(e -> setContent(content, "User I nformation"));
        btnThemes.setOnAction(e -> setContent(content, "Theme Settings"));
        btnPreferences.setOnAction(e -> setContent(content, "Preferences"));
        btnLogout.setOnMouseClicked(e -> SessionManager.logout());

        // Add sidebar + content
        content.setPadding(new Insets(100,0,0,0));
        content.setAlignment(Pos.TOP_CENTER);
        setCenter(content);
        setRight(sidebar);
    }

    private void setContent(VBox content, String text) {
        content.getChildren().clear();
        Label newLabel = new Label(text);
        newLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        content.getChildren().add(newLabel);
    }
}
