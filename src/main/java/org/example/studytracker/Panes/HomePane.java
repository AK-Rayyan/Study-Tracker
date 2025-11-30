package org.example.studytracker.Panes;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import org.example.studytracker.Helpers.NavBar;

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
        // Mouser on hover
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

        // Wrap calendar to prevent stretching
        VBox calendarContainer = new VBox(calendar);
        calendarContainer.setAlignment(Pos.BOTTOM_RIGHT);
        calendarContainer.setPadding(new Insets(20));
        calendarContainer.setPrefSize(430, 430);
        calendarContainer.setMaxSize(430, 430);

        // Overlay using StackPane
        StackPane calendarOverlay = new StackPane(calendarContainer);
        StackPane.setAlignment(calendarContainer, Pos.BOTTOM_RIGHT);
        calendarOverlay.setPickOnBounds(false);

        // Center = your dashboard + calendar overlay
        StackPane layeredCenter = new StackPane(contentGrid, calendarOverlay);
        this.setCenter(layeredCenter);

//        StackPane rootOverlay = new StackPane();
//        AssignmentChecklistOverlay checklist = new AssignmentChecklistOverlay(rootOverlay);
//        rootOverlay.getChildren().add(checklist);
//        rootOverlay.setVisible(false);
        //Causes Error


    }

}