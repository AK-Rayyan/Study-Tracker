package org.example.studytracker.POJO;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import org.example.studytracker.Panes.TasksPane;
import org.example.studytracker.Tables.*;
import org.example.studytracker.TaskEditOverlay;

import java.time.LocalDate;

public class Task extends VBox {
    private int taskID;
    private int userID;
    private int categoryID;
    private int courseID;
    private String taskName;
    private LocalDate dueDate;
    private int priorityId;
    private String status = "INCOMPLETE";
    private int weight;
    private Integer evaluation = null;
    public Button delete = new Button("x");


    public Task(int taskID, int userID, int categoryID, int courseID, String taskName, LocalDate dueDate, int priorityId, String status, int weight, Integer evaluation) {
        this.taskID = taskID;
        this.userID = userID;
        this.categoryID = categoryID;
        this.courseID = courseID;
        this.taskName = taskName;
        this.dueDate = dueDate;
        this.priorityId = priorityId;
        this.status = status;
        this.weight = weight;
        this.evaluation = evaluation;
    }

    public Task(int userID, int categoryID, int courseID, String taskName, LocalDate dueDate, int priorityId, int weight) {
        this.userID = userID;
        this.categoryID = categoryID;
        this.courseID = courseID;
        this.taskName = taskName;
        this.dueDate = dueDate;
        this.priorityId = priorityId;
        this.status = "INCOMPLETE";
        this.weight = weight;
        this.evaluation = null;
    }

    public void createCard() {

        PriorityTable priorityTable = new PriorityTable();
        String priority = priorityTable.getPriority(priorityId).getPriorityLevel();
        String borderColor;

        if (priority.equals("High")) {
            borderColor = "red";
        } else if (priority.equals("Medium")) {
            borderColor = "orange";
        } else {
            borderColor = "green";
        }

        this.setPadding(new Insets(15));
        this.setSpacing(20);
        this.setPrefSize(250, 140);
        this.setStyle("-fx-background-color: #F8F8F8; -fx-background-radius: 12;"
                    + "-fx-border-radius: 12; -fx-border-color: "+ borderColor +"; -fx-border-width: 1; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");



        // Card Header
        StackPane header = new StackPane();
        header.setAlignment(Pos.TOP_CENTER);

        delete.setStyle("-fx-font-weight: bold; -fx-font-size: 14; -fx-background-color: transparent; -fx-text-fill: black;");
        delete.setMaxSize(10, 10);
        delete.setPadding(new Insets(0, 0, 0, 200));
        delete.setAlignment(Pos.TOP_RIGHT);

        Label taskLabel = new Label(taskName);
        taskLabel.setAlignment(Pos.TOP_LEFT);
        taskLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold; -fx-text-fill: #333333;");

        header.getChildren().addAll(delete, taskLabel);
        // Card Header Ends


        // Card Body
        VBox details = new VBox(5);
        details.setAlignment(Pos.CENTER_LEFT);

        CategoryTable categoryTable = new CategoryTable();
        InstructorTable instructorTable = new InstructorTable();
        Label categoryLabel = new Label("Category: " + categoryTable.getCategory(categoryID).getCatName());
        categoryLabel.setStyle("-fx-font-size: 11; -fx-text-fill: purple; -fx-font-weight: bold;");


        CourseTable courseTable = new CourseTable();
        Label courseLabel = new Label("Course: " + courseTable.getCourse(courseID).getCourseName() + " - " + instructorTable.getInstructor(courseTable.getCourse(courseID).getInstructorId()).getName());
        courseLabel.setStyle("-fx-font-size: 11; -fx-text-fill: purple; -fx-font-weight: bold;");

        details.getChildren().addAll(categoryLabel, courseLabel);
        // Card Body Ends


        // Card Footer
        HBox bottomRow = new HBox(15);
        bottomRow.setAlignment(Pos.CENTER_LEFT);

        Label dueDateLabel = new Label("Due: " + dueDate.toString());
        dueDateLabel.setStyle("-fx-font-size: 11; -fx-text-fill: purple; -fx-font-weight: bold;");

        Label weightLabel = new Label("Weight: " + String.valueOf(weight) + "%");
        weightLabel.setStyle("-fx-font-size: 11; -fx-text-fill: purple; -fx-font-weight: bold;");

        bottomRow.getChildren().addAll(dueDateLabel,weightLabel);
        // Card Footer Ends


        this.setAlignment(Pos.TOP_RIGHT);
        this.getChildren().addAll(header, details, bottomRow);

        delete.setOnAction(event -> {
            TaskTable taskTable = new TaskTable();
            TasksPane.cardsDisplay.getChildren().remove(this);
            taskTable.deleteTask(taskID);
        });


        // editing button
        setOnMouseClicked(e -> {
            TaskEditOverlay.getNameField().setText(taskName);
            TaskEditOverlay.getCategoryField().setValue(categoryTable.getCategory(categoryID));
            TaskEditOverlay.getCourseField().setValue(courseTable.getCourse(courseID));
            TaskEditOverlay.getDueDateField().setValue(dueDate);
            TaskEditOverlay.getWeightField().setText(weight + "");
            TaskEditOverlay.getPriorityField().setValue(priorityTable.getPriority(priorityId));

            TasksPane.overlayWrapper.setVisible(true);
            System.out.println("Editing Card");
            TaskEditOverlay.function = "update";
            TaskEditOverlay.editing = this;
        });
    }

    public int getTaskID() {
        return taskID;
    }
    public void setTaskID(int taskID) {
        this.taskID = taskID;
    }

    public int getUserID() {
        return userID;
    }
    public void setUserID(int userID) {
        this.userID = userID;
    }

    public int getCategoryID() {
        return categoryID;
    }
    public void setCategoryID(int categoryID) {
        this.categoryID = categoryID;
    }

    public int getCourseID() {
        return courseID;
    }
    public void setCourseID(int courseID) {
        this.courseID = courseID;
    }

    public String getTaskName() {
        return taskName;
    }
    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public int getPriorityId() {
        return priorityId;
    }
    public void setPriorityId(int priorityId) {
        this.priorityId = priorityId;
    }

    public int getWeight() {
        return weight;
    }
    public void setWeight(int weight) {
        this.weight = weight;
    }

    public Integer getEvaluation() {
        return evaluation;
    }
    public void setEvaluation(Integer evaluation) {
        this.evaluation = evaluation;
    }

    public String getCategoryName() {
        CategoryTable categoryTable = new CategoryTable();
        return categoryTable.getCategory(categoryID).getCatName();
    }

    public String getCourseName() {
        CourseTable courseTable = new CourseTable();
        return courseTable.getCourse(courseID).getCourseName();
    }

}
