package org.example.studytracker.POJO;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.example.studytracker.Panes.TasksPane;

import java.util.Date;

public class Task extends VBox {
    private int taskID;
    private int userID;
    private int categoryID;
    private String courseID;
    private String taskName;
    private Date dueDate;
    private int priorityId;
    private boolean status;
    private int weight;

    public Task(int taskID, int userID, int categoryID, String courseID, String taskName, Date dueDate, int priorityId, boolean status, int weight) {
        this.taskID = taskID;
        this.userID = userID;
        this.categoryID = categoryID;
        this.courseID = courseID;
        this.taskName = taskName;
        this.dueDate = dueDate;
        this.priorityId = priorityId;
        this.status = status;
        this.weight = weight;
    }

    public Task(int userID, int categoryID, String courseID, String taskName, Date dueDate, int priorityId, boolean status, int weight) {
        this.userID = userID;
        this.categoryID = categoryID;
        this.courseID = courseID;
        this.taskName = taskName;
        this.dueDate = dueDate;
        this.priorityId = priorityId;
        this.status = status;
        this.weight = weight;

        setPadding(new Insets(20));
        setSpacing(20);
        setPrefSize(200, 150);
        setStyle("-fx-background-color: khaki; -fx-background-radius: 15;"
                + "-fx-border-radius: 15; -fx-border-color: black;");


        Button deleteButton = new Button("x");
        deleteButton.setStyle("-fx-font-weight: bold; -fx-font-size: 10; -fx-padding: 2 6 2 6;");
        VBox.setMargin(deleteButton, new Insets(0, 0, 0, 140));
        getChildren().add(deleteButton);

        Label taskLabel = new Label(taskName);
        getChildren().addAll(taskLabel);

        // delete button
        deleteButton.setOnAction(event -> {
            TasksPane.cardsDisplay.getChildren().remove(this);
        });

        // editing button
        setOnMouseClicked(e -> {
            TasksPane.overlayWrapper.setVisible(true);;
            System.out.println("Editing Card");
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

    public String getCourseID() {
        return courseID;
    }
    public void setCourseID(String courseID) {
        this.courseID = courseID;
    }

    public String getTaskName() {
        return taskName;
    }
    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public Date getDueDate() {
        return dueDate;
    }
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isStatus() {
        return status;
    }
    public void setStatus(boolean status) {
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
}
