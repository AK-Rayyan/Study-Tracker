package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.Tables.TaskTable;
import org.example.studytracker.Helpers.SessionManager;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public class CalendarWidget extends VBox {

    private GridPane grid; // Store grid so we can clear + redraw
    private Label monthLabel;

    public CalendarWidget() {
        setPadding(new Insets(15));
        setSpacing(10);
        monthLabel = new Label();
        setStyle("-fx-background-color: #FFFFFF; -fx-border-color: gray; -fx-border-radius: 8;");

        grid = new GridPane();
        getChildren().addAll(monthLabel, grid);
        drawCalendar();
    }

    private void drawCalendar() {
        grid.getChildren().clear();  // remove old days

        LocalDate today = LocalDate.now();
        YearMonth yearMonth = YearMonth.from(today);
        Label monthLabel = new Label(yearMonth.getMonth() + " " + yearMonth.getYear());

        // Load tasks
        TaskTable taskTable = new TaskTable();
        List<Task> tasks = taskTable.getAllTasks(SessionManager.getCurrentUser());

        // Day headers
        String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        for (int i = 0; i < days.length; i++) {
            Label label = new Label(days[i]);
            label.setPrefSize(80, 30);
            label.setAlignment(Pos.CENTER);
            grid.add(label, i, 0);
        }

        int startDay = yearMonth.atDay(1).getDayOfWeek().getValue() % 7;
        int daysInMonth = yearMonth.lengthOfMonth();

        int row = 1;
        int col = startDay;

        for (int day = 1; day <= daysInMonth; day++) {

            VBox dayBox = new VBox();
            dayBox.setPrefSize(100, 90);
            dayBox.setPadding(new Insets(5));
            dayBox.setAlignment(Pos.TOP_CENTER);

            LocalDate date = yearMonth.atDay(day);

            Label dateLabel = new Label(String.valueOf(day));
            dayBox.getChildren().add(dateLabel);

            // Show INCOMPLETE tasks
            for (Task task : tasks) {
                if (task.getDueDate().equals(date) && task.getStatus().equals("INCOMPLETE")) {
                    Label taskLabel = new Label("• " + task.getTaskName());
                    taskLabel.setStyle("-fx-font-size: 10; -fx-text-fill: #FF5555;");
                    dayBox.getChildren().add(taskLabel);
                }
            }

            grid.add(dayBox, col, row);

            col++;
            if (col > 6) {
                col = 0;
                row++;
            }
        }
    }

    // Refresh
    public void refresh() {
        drawCalendar();
    }
}
