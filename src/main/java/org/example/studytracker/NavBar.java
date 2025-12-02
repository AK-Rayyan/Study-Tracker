package org.example.studytracker;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Border;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import org.example.studytracker.Helpers.SceneHelper;
import org.example.studytracker.Panes.HomePane;
import org.example.studytracker.Panes.TasksPane;
import org.example.studytracker.Scenes.GraphsScene;
import org.example.studytracker.Scenes.HomeScene;

public class NavBar extends VBox {

    public NavBar() {

        ImageView menu = new ImageView(new Image("menu.png"));
        menu.setFitWidth(40);
        menu.setPreserveRatio(true);
        menu.setPickOnBounds(true);
        menu.getStyleClass().add("nav-bar-logo");
        VBox.setMargin(menu, new Insets(0, 0, 10, 0));

        Label graphs = new Label("Graphs");
        graphs.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        graphs.getStyleClass().add("nav-bar-item");
        graphs.setOnMouseClicked(e -> {
            HelloApplication.mainStage.setScene(new GraphsScene());
            HelloApplication.mainStage.getScene().getStylesheets().add("styles.css");
        });

        Label assignments = new Label("Tasks  ");
        assignments.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        assignments.getStyleClass().add("nav-bar-item");
        assignments.setOnMouseClicked(e -> {
            HelloApplication.mainStage.setScene(SceneHelper.getTasksScene());
            HelloApplication.mainStage.getScene().getStylesheets().add("styles.css");
            TasksPane.displayAllTask();
        });

        Label home = new Label("Home  ");
        home.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        home.getStyleClass().add("nav-bar-item");
        home.setOnMouseClicked(e -> {
            HomePane.refreshList();
            HelloApplication.mainStage.setScene(SceneHelper.getHomeScene());
            HelloApplication.mainStage.getScene().getStylesheets().add("styles.css");
        });

        //not visible by default
        home.setVisible(false);
        graphs.setVisible(false);
        assignments.setVisible(false);

        menu.setOnMouseEntered(e -> {
            home.setVisible(true);
            graphs.setVisible(true);
            assignments.setVisible(true);
                });

        this.setOnMouseExited(e -> {
            home.setVisible(false);
            graphs.setVisible(false);
            assignments.setVisible(false);
        });

        this.getChildren().addAll(menu,home, graphs, assignments);
        this.setPrefWidth(100);
        this.setPadding(new Insets(10, 0, 10, 0));
        this.setSpacing(20);
        this.setAlignment(Pos.TOP_CENTER);
        this.getStyleClass().add("nav-bar-container");


    }

}
