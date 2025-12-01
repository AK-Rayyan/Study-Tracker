package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.Helpers.SessionManager;
import org.example.studytracker.POJO.Priority;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.Tables.CategoryTable;
import org.example.studytracker.Tables.CourseTable;
import org.example.studytracker.Tables.PriorityTable;
import org.example.studytracker.Tables.TaskTable;
import org.example.studytracker.TaskEditOverlay;

import java.time.LocalDate;
import java.util.ArrayList;


public class TasksPane extends StackPane {

    private static final Label heading = new Label("Task");
    private static final Button addCards = new Button("+");
    public static final FlowPane cardsDisplay = new FlowPane(Orientation.HORIZONTAL,20, 20);
    public static final StackPane overlayWrapper = new StackPane();
    private static TaskEditOverlay taskOverlay = new TaskEditOverlay(overlayWrapper, SessionManager.getCurrentUser());


    static {
        overlayWrapper.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
        overlayWrapper.setVisible(false);

        heading.setFont(Font.font(28));

//        Task cardExample = new Task("Quiz", "MAD303", "Example Task", LocalDate.now(), 25);
//        cardsDisplay.getChildren().add(cardExample);

        addCards.setPadding(new Insets(20));
        addCards.setPrefSize(200, 150);
        addCards.setStyle("-fx-background-color: lightgray; -fx-background-radius: 15;"
                + "-fx-border-radius: 15; -fx-border-color: gray;");

        cardsDisplay.setPadding(new Insets(40, 40, 40, 40));
    }

    public TasksPane() {

        displayAllTask();

        overlayWrapper.getChildren().add(taskOverlay);

        VBox mainPage = new VBox(20);
        mainPage.setPadding(new Insets(30));
        mainPage.getChildren().addAll(heading, cardsDisplay);

        ScrollPane scroll = new ScrollPane();
        scroll.setContent(mainPage);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);

        addCards.setOnAction(e -> {
            overlayWrapper.setVisible(true);
        });

        this.getChildren().addAll(scroll, overlayWrapper);
    }

    public static void displayAllTask() {

//        cardsDisplay.getChildren().remove(addCards);
//        newTask.createCard();
//        cardsDisplay.getChildren().addAll(newTask, addCards);

        cardsDisplay.getChildren().clear();

        TaskTable taskTable = new TaskTable();
        ArrayList<Task> taskList = taskTable.getAllTasks(SessionManager.getCurrentUser());
        for (Task task : taskList) {

            task.createCard();
            cardsDisplay.getChildren().add(task);
        }

        cardsDisplay.getChildren().add(addCards);
        overlayWrapper.setVisible(false);
    }

//    public static void refreshTask(Task old) {
//        cardsDisplay.getChildren().remove(old);
//    }
}
