package org.example.studytracker.POJO;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.example.studytracker.Panes.TasksPane;
import org.example.studytracker.Tables.CategoryTable;
import org.example.studytracker.Tables.CourseTable;
import org.example.studytracker.Tables.PriorityTable;
import org.example.studytracker.Tables.TaskTable;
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
    private String evaluation = "UNGRADED";
    public Button delete = new Button("x");


    public Task(int taskID, int userID, int categoryID, int courseID, String taskName, LocalDate dueDate, int priorityId, String status, int weight, String evaluation) {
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

        this.setPadding(new Insets(20));
        this.setSpacing(20);
        this.setPrefSize(200, 150);
        this.setStyle("-fx-background-color: khaki; -fx-background-radius: 15;"
                + "-fx-border-radius: 15; -fx-border-color: black;");


        delete.setStyle("-fx-font-weight: bold; -fx-font-size: 10; -fx-padding: 2 6 2 6;");
        VBox.setMargin(delete, new Insets(0, 0, 0, 140));
        this.getChildren().add(delete);

        Label taskLabel = new Label(taskName);
        CategoryTable categoryTable = new CategoryTable();
        Label categoryLabel = new Label(categoryTable.getCategory(categoryID).getCatName());
        CourseTable courseTable = new CourseTable();
        Label courseLabel = new Label(courseTable.getCourse(courseID).getCourseName());
        Label dueDateLabel = new Label(dueDate.toString());
        Label weightLabel = new Label(String.valueOf(weight));

        this.getChildren().addAll(taskLabel, categoryLabel, courseLabel, dueDateLabel, weightLabel);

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
            PriorityTable priorityTable = new PriorityTable();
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

    public String getEvaluation() {
        return evaluation;
    }
    public void setEvaluation(String evaluation) {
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
