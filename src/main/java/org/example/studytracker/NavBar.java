package org.example.studytracker;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import org.example.studytracker.Helpers.SceneHelper;
import org.example.studytracker.Panes.HomePane;
import org.example.studytracker.Panes.TasksPane;
import org.example.studytracker.Scenes.HomeScene;

public class NavBar extends VBox {

    public NavBar() {

        Text graphs = new Text("Graphs");
        graphs.setFont(Font.font("Arial", FontWeight.BOLD, 15));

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




        this.getChildren().addAll(home, graphs, assignments);

        this.setSpacing(100);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(0,0,0,25));


    }

}
