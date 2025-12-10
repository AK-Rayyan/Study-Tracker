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
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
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
    private static StackPane collapsibleCalendar;

    private static StackPane layeredCenter;
    static CalendarWidget calendar = new CalendarWidget();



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
        navBar.setAlignment(Pos.TOP_LEFT);

        //Control Center
        ControlCenter controlCenter = new ControlCenter();
        this.setRight(controlCenter);
        controlCenter.setAlignment(Pos.TOP_RIGHT);


        // Calendar widget
        calendar.setPrefSize(400, 400);
        calendar.setMaxSize(400, 400);

        // Collapsed calendar icon
        ImageView calendarIcon = new ImageView(new Image(getClass().getResource("/Calendar.jpg").toExternalForm()));
        calendarIcon.setFitWidth(50);
        calendarIcon.setPreserveRatio(true);

        // Back button icon to collapse the calendar
        ImageView backButton = new ImageView(new Image(getClass().getResource("/BackButton.jpg").toExternalForm()));
        backButton.setFitWidth(40);
        backButton.setPreserveRatio(true);
        backButton.setVisible(false);

        VBox expandedCalendarContainer = new VBox(backButton, calendar);
        expandedCalendarContainer.setAlignment(Pos.BOTTOM_RIGHT);
        expandedCalendarContainer.setSpacing(10);
        expandedCalendarContainer.setPadding(new Insets(20));

        // Container holds EITHER icon OR expanded calendar
        collapsibleCalendar = new StackPane(calendarIcon);
        collapsibleCalendar.setAlignment(Pos.BOTTOM_RIGHT);
        collapsibleCalendar.setPickOnBounds(false);

        // Expand Calendar
        calendarIcon.setOnMouseClicked(e -> {
            calendar.refresh();
            collapsibleCalendar.getChildren().clear();
            collapsibleCalendar.getChildren().add(expandedCalendarContainer);
            backButton.setVisible(true);  // show back button only when expanded
        });

        //collapse trigger
        backButton.setOnMouseClicked(e -> {
            collapsibleCalendar.getChildren().clear();
            collapsibleCalendar.getChildren().add(calendarIcon);
            backButton.setVisible(false);
        });


        // Center = dashboard + assignment cards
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
                    calendar.refresh();

                } else if (task.getDueDate().isEqual(LocalDate.now())) {
                    today.add(task);
                    calendar.refresh();
                } else {
                    upcoming.add(task);
                    calendar.refresh();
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
        pastCard.setTranslateX(-160);     // LEFT TOP
        pastCard.setTranslateY(-180);

        todayCard.setTranslateX(-160);    // LEFT BOTTOM
        todayCard.setTranslateY(80);

        upcomingCard.setTranslateX(200);  // ABOVE CALENDAR
        upcomingCard.setTranslateY(-180);

        ungradedCard.setTranslateX(200);
        ungradedCard.setTranslateY(80);

        layeredCenter.getChildren().clear();
        layeredCenter.getChildren().addAll(pastCard, todayCard, upcomingCard, ungradedCard, collapsibleCalendar, gradingOverlay);

    }
}
