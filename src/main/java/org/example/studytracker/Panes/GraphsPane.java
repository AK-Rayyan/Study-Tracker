package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.Helpers.ControlCenter;
import org.example.studytracker.Helpers.SessionManager;
import org.example.studytracker.NavBar;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.Scenes.HomeScene;
import org.example.studytracker.Tables.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GraphsPane extends BorderPane {

    private PieChart statusChart;
    private PieChart priorityChart;
    private BarChart<String, Number> courseChart;
    private BarChart<String, Number> categoryChart;
    private VBox contentBox;
    private ControlCenter controlCenter = new ControlCenter();
    private NavBar navBar = new NavBar();

    public GraphsPane() {
        contentBox = new VBox(30);
        contentBox.setPadding(new Insets(20));

        buildCharts();

        GridPane grid = new GridPane();
        grid.setHgap(25);
        grid.setVgap(25);


        grid.add(statusChart, 0, 0);
        grid.add(priorityChart, 1, 0);
        grid.add(courseChart, 0, 1);
        grid.add(categoryChart, 1, 1);
        grid.setAlignment(Pos.CENTER);


        setCenter(grid);
//        VBox navAndControlBox = new VBox(100);
//        navAndControlBox.getChildren().addAll(controlCenter, navBar);
        navBar.setAlignment(Pos.CENTER_RIGHT);
        setLeft(navBar);
        setRight(controlCenter);

        this.setOnKeyPressed(e -> {
            if(e.getCode() == KeyCode.ESCAPE) {
                HelloApplication.mainStage.setScene(new HomeScene());
            }
        });
    }

    private void buildCharts() {
        ArrayList<Task> tasks =
                new TaskTable().getAllTasks(SessionManager.getCurrentUser());

        statusChart = createTaskStatusChart(tasks);
        priorityChart = createPriorityChart(tasks);
        courseChart = createTasksPerCourseChart(tasks);
        categoryChart = createTasksPerCategoryChart(tasks);

        contentBox.getChildren().clear();
        contentBox.getChildren().addAll(
                statusChart,
                priorityChart,
                courseChart,
                categoryChart
        );
    }

    //ppie charts

    private PieChart createTaskStatusChart(ArrayList<Task> tasks) {
        PieChart chart = new PieChart();
        chart.setTitle("Task Status");

        int incomplete = 0;
        int complete = 0;

        for (Task t : tasks) {
            if ("COMPLETE".equalsIgnoreCase(t.getStatus())) complete++;
            else incomplete++;
        }

        if (incomplete > 0) chart.getData().add(new PieChart.Data("Incomplete", incomplete));
        if (complete > 0) chart.getData().add(new PieChart.Data("Complete", complete));

        return chart;
    }

    private PieChart createPriorityChart(ArrayList<Task> tasks) {
        PieChart chart = new PieChart();
        chart.setTitle("Tasks by Priority Level");

        int high = 0, medium = 0, low = 0;

        for (Task t : tasks) {
            int p = t.getPriorityId();

            if (p == 1) high++;
            else if (p == 2) medium++;
            else if (p == 3) low++;
        }

        if (high > 0) chart.getData().add(new PieChart.Data("High Priority", high));
        if (medium > 0) chart.getData().add(new PieChart.Data("Medium Priority", medium));
        if (low > 0) chart.getData().add(new PieChart.Data("Low Priority", low));

        return chart;
    }

    //bar charts
    private BarChart<String, Number> createTasksPerCourseChart(ArrayList<Task> tasks) {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();

        xAxis.setLabel("Course");
        yAxis.setLabel("Number of Tasks");

        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        chart.setTitle("Tasks Per Course");

        Map<String, Integer> map = new HashMap<>();
        CourseTable courseTable = new CourseTable();

        for (Task t : tasks) {
            String courseName = courseTable.getCourse(t.getCourseID()).getCourseName();
            map.put(courseName, map.getOrDefault(courseName, 0) + 1);
        }

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Tasks");

        for (String course : map.keySet()) {
            series.getData().add(new XYChart.Data<>(course, map.get(course)));
        }

        chart.getData().add(series);
        return chart;
    }

    private BarChart<String, Number> createTasksPerCategoryChart(ArrayList<Task> tasks) {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();

        xAxis.setLabel("Category");
        yAxis.setLabel("Number of Tasks");


        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        chart.setTitle("Tasks Per Category");

        Map<String, Integer> map = new HashMap<>();

        for (Task t : tasks) {
            String category = t.getCategoryName();
            map.put(category, map.getOrDefault(category,0) + 1);
        }

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Tasks");

        for (String category : map.keySet()) {
            series.getData().add(new XYChart.Data<>(category, map.get(category)));
        }

        chart.getData().add(series);
        return chart;
    }

}
