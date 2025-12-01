package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.example.studytracker.Helpers.ControlCenter;
import org.example.studytracker.NavBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import org.example.studytracker.AssignmentChecklistOverlay;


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

        // Calendar (bigger size)
        CalendarWidget calendar = new CalendarWidget();
        calendar.setPrefSize(400, 400);
        calendar.setMaxSize(400, 400);

        VBox calendarContainer = new VBox(calendar);
        calendarContainer.setAlignment(Pos.BOTTOM_RIGHT);
        calendarContainer.setPadding(new Insets(20));
        calendarContainer.setPrefSize(430, 430);
        calendarContainer.setMaxSize(430, 430);

        StackPane calendarOverlay = new StackPane(calendarContainer);
        StackPane.setAlignment(calendarContainer, Pos.BOTTOM_RIGHT);
        calendarOverlay.setPickOnBounds(false);

        // Center = dashboard + calendar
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
        pastCard.setTranslateX(-210);     // LEFT TOP
        pastCard.setTranslateY(-180);

        todayCard.setTranslateX(-210);    // LEFT BOTTOM
        todayCard.setTranslateY(80);

        upcomingCard.setTranslateX(250);  // ABOVE CALENDAR
        upcomingCard.setTranslateY(-180);

        layeredCenter.getChildren().addAll(pastCard, todayCard, upcomingCard);

        // Calendar over the Assignment overlay
        layeredCenter.getChildren().add(calendarOverlay);
    }
}
