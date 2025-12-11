package org.example.studytracker;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import org.example.studytracker.Helpers.ControlCenter;
import org.example.studytracker.Helpers.SceneHelper;
import org.example.studytracker.Panes.HomePane;
import org.example.studytracker.Panes.TasksPane;
import org.example.studytracker.Scenes.GraphsScene;
import org.example.studytracker.Scenes.HomeScene;
import org.example.studytracker.Scenes.TasksScene;

public class NavBar extends VBox {

    private final double COLLAPSED_WIDTH = 60;
    private final double EXPANDED_WIDTH = 180;
    private boolean isExpanded = false;
    ImageView menu = new ImageView(new Image("menu.png"));

    StackPane menuWrapper = new StackPane(menu);

    public NavBar() {

        setPrefWidth(COLLAPSED_WIDTH);
        setMinWidth(COLLAPSED_WIDTH);
        setMaxWidth(EXPANDED_WIDTH);

        menu.setFitWidth(40);
        menu.setPreserveRatio(true);
        VBox.setMargin(menu, new Insets(0, 0, 10, 0));

        menuWrapper.setAlignment(Pos.CENTER);
        menuWrapper.setPrefWidth(60);
        menuWrapper.setMinWidth(60);
        menuWrapper.setMaxWidth(60);



        Label graphs = new Label("Graphs");
        graphs.setFont(javafx.scene.text.Font.font("Arial", javafx.scene.text.FontWeight.BOLD, 15));
        graphs.setOnMouseClicked(e -> {
            HelloApplication.mainStage.setScene(new GraphsScene());
            HelloApplication.mainStage.getScene().getStylesheets().add("styles.css");
        });

        Label tasks = new Label("Tasks");
        tasks.setFont(javafx.scene.text.Font.font("Arial", javafx.scene.text.FontWeight.BOLD, 15));
        tasks.setOnMouseClicked(e -> {
            HelloApplication.mainStage.setScene(SceneHelper.getTasksScene());
            TasksPane.controlCenter.refreshUsername();
            HelloApplication.mainStage.getScene().getStylesheets().add("styles.css");
            TasksPane.displayAllTask();
        });

        Label home = new Label("Home");
        home.setFont(javafx.scene.text.Font.font("Arial", javafx.scene.text.FontWeight.BOLD, 15));
        home.setOnMouseClicked(e -> {
            HomePane.refreshList();
            HelloApplication.mainStage.setScene(new HomeScene());
            HelloApplication.mainStage.getScene().getStylesheets().add("styles.css");
        });

        //nav  styles
        graphs.getStyleClass().add("nav-item");
        home.getStyleClass().add("nav-item");
        tasks.getStyleClass().add("nav-item");


        // Hide items initially
        home.setVisible(false);
        graphs.setVisible(false);
        tasks.setVisible(false);

        getChildren().addAll(menuWrapper, home, graphs, tasks);

        setPadding(new Insets(10, 0, 10, 0));
        setSpacing(20);
        setAlignment(Pos.TOP_CENTER);
        getStyleClass().add("nav-bar-container");

        // Hover events
        setOnMouseEntered(e -> {
            if (!isExpanded) expand(home, graphs, tasks);
        });

        setOnMouseExited(e -> {
            if (isExpanded) collapse(home, graphs, tasks);
        });
    }

    private void expand(Label home, Label graphs, Label tasks) {
        isExpanded = true;

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(prefWidthProperty(), COLLAPSED_WIDTH)),
                new KeyFrame(Duration.millis(250), new KeyValue(prefWidthProperty(), EXPANDED_WIDTH))
        );
        timeline.play();


        home.setVisible(true);
        graphs.setVisible(true);
        tasks.setVisible(true);
        if (!menuWrapper.getStyleClass().contains("burgerExpanded"))
            menuWrapper.getStyleClass().add("burgerExpanded");
    }

    private void collapse(Label home, Label graphs, Label tasks) {
        isExpanded = false;

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(prefWidthProperty(), EXPANDED_WIDTH)),
                new KeyFrame(Duration.millis(250), new KeyValue(prefWidthProperty(), COLLAPSED_WIDTH))
        );
        timeline.play();

        timeline.setOnFinished(e -> {
            home.setVisible(false);
            graphs.setVisible(false);
            tasks.setVisible(false);
        });
        menuWrapper.getStyleClass().remove("burgerExpanded");
    }
}
