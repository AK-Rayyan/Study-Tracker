package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.example.studytracker.AssignmentChecklistOverlay;
import org.example.studytracker.NavBar;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.List;

public class HomePane extends BorderPane {

    public HomePane() {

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

        // Calendar widget
        CalendarWidget calendar = new CalendarWidget();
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
        StackPane collapsibleCalendar = new StackPane(calendarIcon);
        collapsibleCalendar.setAlignment(Pos.BOTTOM_RIGHT);
        collapsibleCalendar.setPickOnBounds(false);

        // Expand Calendar
        calendarIcon.setOnMouseClicked(e -> {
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
        StackPane layeredCenter = new StackPane(contentGrid);
        this.setCenter(layeredCenter);

        // Sample Data
        List<String> past = List.of("Math HW", "JavaFX Project");
        List<String> today = List.of("Study for Test", "Lab Assignment");
        List<String> upcoming = List.of("Final Exam", "Presentation");

        AssignmentChecklistOverlay pastCard = new AssignmentChecklistOverlay("Past Due", past);
        AssignmentChecklistOverlay todayCard = new AssignmentChecklistOverlay("Today", today);
        AssignmentChecklistOverlay upcomingCard = new AssignmentChecklistOverlay("Upcoming", upcoming);

        // Positions
        pastCard.setTranslateX(-210);
        pastCard.setTranslateY(-180);

        todayCard.setTranslateX(-210);
        todayCard.setTranslateY(80);

        upcomingCard.setTranslateX(250);
        upcomingCard.setTranslateY(-180);

        layeredCenter.getChildren().addAll(pastCard, todayCard, upcomingCard);
        layeredCenter.getChildren().add(collapsibleCalendar);
    }
}
