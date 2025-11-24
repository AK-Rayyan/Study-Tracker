package org.example.studytracker.Scenes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class HomePageScene {

    public Scene getScene(Stage stage) {

        VBox navBar = new VBox(20);
        navBar.setPadding(new Insets(20));
        navBar.setPrefWidth(150);
        navBar.setStyle("-fx-background-color: #2E2E2E;");

        Label navTitle = new Label("Menu");
        navTitle.setStyle("-fx-font-size: 20; -fx-text-fill: white; -fx-font-weight: bold;");
        Label item1 = new Label("Dashboard");
        Label item2 = new Label("Sessions");
        Label item3 = new Label("Tasks");
        Label item4 = new Label("Settings");
        item1.setStyle("-fx-text-fill: white;");
        item2.setStyle("-fx-text-fill: white;");
        item3.setStyle("-fx-text-fill: white;");
        item4.setStyle("-fx-text-fill: white;");
        navBar.getChildren().addAll(navTitle, item1, item2, item3, item4);

        HBox topBar = new HBox();
        topBar.setPadding(new Insets(10, 20, 10, 10));

        Label homeLabel = new Label("Home");
        homeLabel.setStyle("-fx-font-size: 28; -fx-font-weight: bold;");
        HBox.setHgrow(homeLabel, Priority.ALWAYS);

        Circle profileIcon = new Circle(18, Color.LIGHTGRAY);
        HBox header = new HBox(homeLabel, profileIcon);
        header.setAlignment(Pos.CENTER_RIGHT);
        header.setSpacing(15);

        GridPane contentGrid = new GridPane();
        contentGrid.setPadding(new Insets(20));
        contentGrid.setHgap(20);
        contentGrid.setVgap(20);

        VBox pastDueBox = new VBox(5);
        Label pastDueLabel = new Label("Past Due");
        ListView<String> pastDueList = new ListView<>();
        pastDueList.getItems().addAll("COMP155 Assignment", "English Essay");
        pastDueBox.getChildren().addAll(pastDueLabel, pastDueList);
        contentGrid.add(pastDueBox, 0, 0);

        VBox upcomingBox = new VBox(5);
        Label upcomingLabel = new Label("Upcoming");
        ListView<String> upcomingList = new ListView<>();
        upcomingList.getItems().addAll("Group Project", "Lab due Friday");
        upcomingBox.getChildren().addAll(upcomingLabel, upcomingList);
        contentGrid.add(upcomingBox, 1, 0);

        VBox todayBox = new VBox(5);
        Label todayLabel = new Label("Today");
        ListView<String> todayList = new ListView<>();
        todayList.getItems().addAll("Read chapter 4", "Review midterm notes");
        todayBox.getChildren().addAll(todayLabel, todayList);
        contentGrid.add(todayBox, 0, 1);

        VBox calendarBox = new VBox(10);
        Label calendarLabel = new Label("Calendar");
        DatePicker datePicker = new DatePicker();
        datePicker.setPrefWidth(200);
        calendarBox.getChildren().addAll(calendarLabel, datePicker);
        contentGrid.add(calendarBox, 1, 1);

        BorderPane root = new BorderPane();
        root.setLeft(navBar);
        root.setTop(header);
        root.setCenter(contentGrid);

        return new Scene(root, 1024, 768);
    }
}
