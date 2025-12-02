package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.time.LocalDate;
import java.time.YearMonth;

public class CalendarWidget extends VBox {

    private ImageView close = new ImageView(new Image("close.png"));

    public CalendarWidget() {
        setPadding(new Insets(15));
        setSpacing(10);
        setStyle("-fx-background-color: #FFFFFF; -fx-border-color: gray; -fx-border-radius: 8;");

        LocalDate today = LocalDate.now();
        YearMonth yearMonth = YearMonth.from(today);

        // Month Header
        Label monthLabel = new Label(yearMonth.getMonth() + " " + yearMonth.getYear());
        monthLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");
        monthLabel.setAlignment(Pos.CENTER);

        // Grid (7 columns)
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(10));

        // Day Headers
        String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        for (int i = 0; i < days.length; i++) {
            Label dayLabel = new Label(days[i]);
            dayLabel.setPrefSize(80, 30);
            dayLabel.setAlignment(Pos.CENTER);
            dayLabel.setStyle("-fx-font-weight: bold;");
            grid.add(dayLabel, i, 0);
        }

        // Calendar Day Cells
        int startDay = yearMonth.atDay(1).getDayOfWeek().getValue() % 7;
        int daysInMonth = yearMonth.lengthOfMonth();

        int row = 1;
        int col = startDay;

        for (int day = 1; day <= daysInMonth; day++) {
            VBox dayBox = new VBox();
            dayBox.setPrefSize(100, 90);
            dayBox.setAlignment(Pos.TOP_CENTER);
            dayBox.setSpacing(5);
            dayBox.setPadding(new Insets(5));
            dayBox.setCursor(Cursor.HAND);
            dayBox.setStyle("-fx-background-color: #F3F3F3; -fx-border-color: lightgray; -fx-border-radius: 5;");


            Label dateLabel = new Label(String.valueOf(day));
            dateLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");

            //Highlights
            if (day == today.getDayOfMonth()) {
                dayBox.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-border-radius: 5;");
                dateLabel.setTextFill(Color.WHITE);
            }

            dayBox.getChildren().add(dateLabel);

            // ADD ASSIGNMENT PLACEHOLDER
            // You can later replace this with real assignments from SQL
            Label exampleTask = new Label("+ Add Task");
            exampleTask.setStyle("-fx-font-size: 10; -fx-text-fill: gray;");
            dayBox.getChildren().add(exampleTask);

            // Click Event
            int clickedDay = day;
            dayBox.setOnMouseClicked(e -> {
                System.out.println("Clicked Day: " + clickedDay);
                // OPEN POPUP FOR ASSIGNMENT (Later!)
            });

            grid.add(dayBox, col, row);

            col++;
            if (col > 6) { col = 0; row++; }
        }

        getChildren().addAll(monthLabel, grid);
    }
}
