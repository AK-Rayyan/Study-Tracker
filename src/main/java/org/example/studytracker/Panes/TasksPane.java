package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.Helpers.ControlCenter;
import org.example.studytracker.Helpers.SessionManager;
import org.example.studytracker.NavBar;
import org.example.studytracker.POJO.Priority;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.Tables.CategoryTable;
import org.example.studytracker.Tables.CourseTable;
import org.example.studytracker.Tables.PriorityTable;
import org.example.studytracker.Tables.TaskTable;
import org.example.studytracker.TaskEditOverlay;

import java.time.LocalDate;
import java.util.ArrayList;


public class TasksPane extends StackPane{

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

        BorderPane topBar = new BorderPane();
        topBar.setPadding(new Insets(10));
        ControlCenter controlCenter = new ControlCenter();
        ImageView menu = new ImageView(new Image("menu.png"));
        NavBar navBar = new NavBar();

        menu.setFitWidth(35);
        menu.setPreserveRatio(true);
        menu.setPickOnBounds(true);
        topBar.setLeft(menu);
        topBar.setRight(controlCenter);
        topBar.setMaxHeight(80);

        displayAllTask();

        overlayWrapper.getChildren().addAll(taskOverlay);

        VBox mainPage = new VBox(20);
        mainPage.setPadding(new Insets(30));
        mainPage.getChildren().addAll(heading, cardsDisplay);

        BorderPane borderPane = new BorderPane();
        borderPane.setLeft(navBar);
        borderPane.setStyle("-fx-background-color: gray;");
        borderPane.setMaxWidth(90);
        borderPane.setVisible(false);

        menu.setOnMouseClicked(event -> {
            borderPane.setVisible(!borderPane.isVisible());
        });



        ScrollPane scroll = new ScrollPane();
        scroll.setContent(mainPage);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);

        addCards.setOnAction(e -> {
            overlayWrapper.setVisible(true);
        });

        this.getChildren().addAll(scroll, overlayWrapper, borderPane, topBar);

        StackPane.setAlignment(topBar, Pos.TOP_CENTER);
        StackPane.setAlignment(borderPane, Pos.CENTER_LEFT);

    }



    public static void displayAllTask() {

//        cardsDisplay.getChildren().remove(addCards);
//        newTask.createCard();
//        cardsDisplay.getChildren().addAll(newTask, addCards);

        cardsDisplay.getChildren().clear();

        TaskTable taskTable = new TaskTable();
        ArrayList<Task> taskList = taskTable.getAllTasks(SessionManager.getCurrentUser());
        for (Task task : taskList) {

            if (task.getStatus().equals("INCOMPLETE")) {
                task.createCard();
                cardsDisplay.getChildren().add(task);
            }
        }

        cardsDisplay.getChildren().add(addCards);
        overlayWrapper.setVisible(false);
    }

//    public static void refreshTask(Task old) {
//        cardsDisplay.getChildren().remove(old);
//    }
}
