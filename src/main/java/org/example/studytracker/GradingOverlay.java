package org.example.studytracker;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.Panes.HomePane;
import org.example.studytracker.Tables.CourseTable;
import org.example.studytracker.Tables.InstructorTable;
import org.example.studytracker.Tables.TaskTable;


public class GradingOverlay extends StackPane {

    private VBox vBox = new VBox(20);
    private Label title = new Label("Grade Your Task");

    private ImageView close = new ImageView(new Image("close.png"));

    private Label taskInfoLabel = new Label("");
    private Label gradeLabel = new Label("Grade: ");
    private TextField gradeField = new TextField();

    private String symbol = "%";
    private Button change = new Button(symbol);

    private TextField ofField = new TextField();
    private TextField outOfField = new TextField();

    private GridPane formGrid = new GridPane();

    public Button submit = new Button("save");

    public GradingOverlay() {

        close.setFitHeight(50);
        close.setFitWidth(50);
        StackPane.setAlignment(close, Pos.TOP_RIGHT);

        taskInfoLabel.setTextFill(Color.WHITE);
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-padding: 20px 0 0 0;");

        gradeLabel.setTextFill(Color.WHITE);
        gradeField.setMaxWidth(60);

        ofField.setMaxWidth(43);
        ofField.setPromptText(" Got");
        outOfField.setMaxWidth(43);
        outOfField.setPromptText("From");

        change.setMaxWidth(30);

        HBox percent = new HBox(10);
        percent.setAlignment(Pos.CENTER_LEFT);
        percent.getChildren().addAll(gradeField, change);

        submit.disableProperty().bind(
                gradeField.textProperty().isEmpty()
        );

        // Form
        formGrid.setPadding(new Insets(0, 30, 0, 10));
        formGrid.setHgap(10);
        formGrid.setVgap(15);
        formGrid.setAlignment(Pos.CENTER);

        formGrid.add(gradeLabel, 0, 0);
        formGrid.add(percent, 1, 0);

        change.setOnAction(e -> {

            formGrid.getChildren().clear();
            gradeField.clear();
            ofField.clear();
            outOfField.clear();

            if (symbol.equals("/")) {
                change.setText("%");
                symbol = "%";

                percent.getChildren().clear();
                percent.getChildren().addAll(gradeField, change);

                formGrid.add(gradeLabel, 0, 0);
                formGrid.add(percent, 1, 0);

                submit.disableProperty().unbind();
                submit.disableProperty().bind(
                        gradeField.textProperty().isEmpty()
                );

            } else {
                symbol = "/";
                change.setText("/");

                percent.getChildren().clear();
                percent.getChildren().addAll(ofField, change, outOfField);

                formGrid.add(gradeLabel, 0, 0);
                formGrid.add(percent, 1, 0);

                submit.disableProperty().unbind();
                submit.disableProperty().bind(
                        ofField.textProperty().isEmpty()
                                .or(outOfField.textProperty().isEmpty())
                );
            }
        });

        vBox.getChildren().addAll(title, taskInfoLabel, formGrid, submit);
        vBox.setAlignment(Pos.TOP_CENTER);
        vBox.setStyle("-fx-padding: 20px 0 0 5px; -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0.5, 0, 0);");

        this.setStyle("-fx-background-color: #333333; -fx-background-radius: 17;" + "-fx-border-radius: 15; -fx-border-color: black; -fx-border-width: 2;");
        this.setMaxSize(400, 250);
        this.getChildren().addAll(vBox, close);

    }

    public void showForTask(Task task) {

        gradeField.clear();
        ofField.clear();
        outOfField.clear();

        TaskTable taskTable = new TaskTable();
        InstructorTable instructorTable = new InstructorTable();
        CourseTable courseTable = new CourseTable();
        taskInfoLabel.setText(task.getTaskName() + " - " + instructorTable.getInstructor(courseTable.getCourse(task.getCourseID()).getInstructorId()));

        close.setOnMouseClicked(e -> {
            gradeField.clear();
            this.setVisible(false);

            HomePane.refreshList();
        });

        submit.setOnAction(e -> {

            if (symbol.equals("%")) {
                task.setEvaluation(Integer.valueOf(gradeField.getText()));
            } else {
                double grade =  (Double.parseDouble(ofField.getText()) / Double.parseDouble(outOfField.getText())) * 100;
                task.setEvaluation((int) Math.round(grade));
            }

            taskTable.updateTask(task);
            this.setVisible(false);

            HomePane.refreshList();
        });

        this.setVisible(true);
    }


}
