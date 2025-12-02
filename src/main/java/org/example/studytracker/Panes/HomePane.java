package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.example.studytracker.GradingOverlay;
import org.example.studytracker.Helpers.ControlCenter;
import org.example.studytracker.Helpers.SessionManager;
import org.example.studytracker.NavBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import org.example.studytracker.AssignmentChecklistOverlay;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.Tables.TaskTable;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HomePane extends BorderPane {


    private static AssignmentChecklistOverlay pastCard;
    private static AssignmentChecklistOverlay todayCard;
    private static AssignmentChecklistOverlay upcomingCard;
    private static AssignmentChecklistOverlay ungradedCard;

    public static GradingOverlay gradingOverlay = new GradingOverlay();
    private static StackPane calendarOverlay = new StackPane();

    private static StackPane layeredCenter;


    public HomePane() {

        gradingOverlay.setVisible(false);

        GridPane contentGrid = new GridPane();
        contentGrid.setPadding(new Insets(20));
        contentGrid.setHgap(20);
        contentGrid.setVgap(20);

        setCenter(new Label("Home"));

        //nav bar
        NavBar navBar = new NavBar();
        this.setLeft(navBar);
        navBar.setVisible(false);

        //nav bar button
        ImageView menu = new ImageView(new Image("menu.png"));
        menu.setFitWidth(45);
        menu.setPreserveRatio(true);
        menu.setPickOnBounds(true);
        this.setTop(menu);
        menu.setOnMouseEntered(e -> navBar.setVisible(true));
        navBar.setOnMouseExited(e -> {
            if (!menu.isHover()) {
                navBar.setVisible(false);
            }
        });

        // Calendar (bigger size)
        CalendarWidget calendar = new CalendarWidget();
        calendar.setPrefSize(400, 400);
        calendar.setMaxSize(400, 400);

        VBox calendarContainer = new VBox(calendar);
        calendarContainer.setAlignment(Pos.BOTTOM_RIGHT);
        calendarContainer.setPadding(new Insets(20));
        calendarContainer.setPrefSize(430, 430);
        calendarContainer.setMaxSize(430, 430);

        calendarOverlay = new StackPane(calendarContainer);
        calendarOverlay.setVisible(false);
        StackPane.setAlignment(calendarContainer, Pos.BOTTOM_RIGHT);
        calendarOverlay.setPickOnBounds(false);

        // Center = dashboard + calendar
        layeredCenter = new StackPane(contentGrid);
        this.setCenter(layeredCenter);


        refreshList();
    }

    public static void refreshList() {

        // Data Lists
        TaskTable taskTable = new TaskTable();
        ArrayList<Task> taskList = taskTable.getAllTasks(SessionManager.getCurrentUser());

        ArrayList<Task> past = new ArrayList<>();
        ArrayList<Task> today = new ArrayList<>();
        ArrayList<Task> upcoming = new ArrayList<>();
        ArrayList<Task> ungraded = new ArrayList<>();

        for (Task task : taskList) {

            if(!(task.getStatus().equals("COMPLETE"))) {

                if (task.getDueDate().isBefore(LocalDate.now())) {
                    past.add(task);
                } else if (task.getDueDate().isEqual(LocalDate.now())) {
                    today.add(task);
                } else {
                    upcoming.add(task);
                }

            } else if (task.getStatus().equals("COMPLETE") && task.getEvaluation() == null) {
                ungraded.add(task);
            }
        }

        pastCard = new AssignmentChecklistOverlay("Past Due", past);
        todayCard = new AssignmentChecklistOverlay("Today", today);
        upcomingCard = new AssignmentChecklistOverlay("Upcoming", upcoming);
        ungradedCard = new AssignmentChecklistOverlay("Ungraded", ungraded);

        // Positions
        pastCard.setTranslateX(-210);     // LEFT TOP
        pastCard.setTranslateY(-180);

        todayCard.setTranslateX(-210);    // LEFT BOTTOM
        todayCard.setTranslateY(80);

        upcomingCard.setTranslateX(250);  // ABOVE CALENDAR
        upcomingCard.setTranslateY(-180);

        ungradedCard.setTranslateX(250);
        ungradedCard.setTranslateY(80);

        layeredCenter.getChildren().clear();
        layeredCenter.getChildren().addAll(pastCard, todayCard, upcomingCard, ungradedCard, calendarOverlay, gradingOverlay);

    }
}
