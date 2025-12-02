package org.example.studytracker;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.Panes.HomePane;
import org.example.studytracker.Tables.TaskTable;

import java.util.List;

public class AssignmentChecklistOverlay extends ScrollPane {

    private VBox contentVBox = new VBox();

    public AssignmentChecklistOverlay(String titleText, List<Task> tasks) {

        TaskTable taskTable = new TaskTable();

        // Card
        contentVBox.setStyle("-fx-background-color: #2b2b2b; ");
        contentVBox.setPadding(new Insets(15));
        contentVBox.setSpacing(10);
        contentVBox.setAlignment(Pos.TOP_LEFT);
        contentVBox.setMinHeight(240);

        // Limit Card Size
        this.setMaxSize(300, 240);
        this.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 10, 0.5, 0, 3);");
        this.setFitToWidth(true);
        this.setContent(contentVBox);
        this.getStyleClass().add("assignment-card");

        Label title = new Label(titleText);
        title.setStyle("-fx-font-size: 16; -fx-font-weight: bold; -fx-text-fill: white;");
        contentVBox.getChildren().add(title);


        // ADD TASKS
        for (Task task : tasks) {
            CheckBox cb = new CheckBox(task.getTaskName());
            cb.setTextFill(Color.LIGHTGRAY);

            cb.setOnAction(e -> {

                task.setStatus("COMPLETE");
                taskTable.updateTask(task);
                tasks.remove(task);
                contentVBox.getChildren().remove(cb);

                GradingOverlay gradingOverlay = HomePane.gradingOverlay;
                HomePane.gradingOverlay.toFront();
                gradingOverlay.showForTask(task);
            });

            contentVBox.getChildren().add(cb);
        }
    }
}
