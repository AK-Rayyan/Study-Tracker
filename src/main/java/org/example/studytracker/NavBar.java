package org.example.studytracker;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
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
        menu.setFitWidth(45);
        menu.setPreserveRatio(true);
        menu.setPickOnBounds(true);




        Text graphs = new Text("Graphs");
        graphs.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        graphs.setOnMouseClicked(e -> {
            HelloApplication.mainStage.setScene(new GraphsScene());
        });


        Text assignments = new Text("Tasks");
        assignments.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        assignments.setOnMouseClicked(e -> {
            HelloApplication.mainStage.setScene(SceneHelper.getTasksScene());
            TasksPane.displayAllTask();
        });

        Text home = new Text("Home");
        home.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        home.setOnMouseClicked(e -> {
            HomePane.refreshList();
            HelloApplication.mainStage.setScene(SceneHelper.getHomeScene());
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

        this.setSpacing(100);
        this.setAlignment(Pos.CENTER);


    }

}
