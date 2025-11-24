package org.example.studytracker;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.util.StringConverter;
import org.example.studytracker.POJO.Category;
import org.example.studytracker.POJO.Course;
import org.example.studytracker.POJO.User;
import org.example.studytracker.POJO.UserCategory;
import org.example.studytracker.Panes.TasksPane;
import org.example.studytracker.Tables.UserCategoryTable;

import java.util.concurrent.locks.Condition;

public class TaskEditOverlay extends StackPane {

    private static VBox vBox = new VBox(20);
    private static Label title = new Label("Edit Task");

    private static ImageView close = new ImageView(new Image("close.png"));

    private static Label nameLabel = new Label("Name: ");
    private static TextField nameField = new TextField();

    private static Label categoryLabel = new Label("Category: ");
    private static ComboBox<Category> categoryField = new ComboBox<>();

    private static Label courseLabel = new Label("Course: ");
    private static ComboBox<Course> courseField = new ComboBox<>();

    private static Label dueDateLabel = new Label("Due Date: ");
    private static DatePicker dueDateField = new DatePicker();

    private static GridPane formGrid = new GridPane();

    private static Button submit = new Button("save");

    static {
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-padding: 20px 0 0 0;");
        nameLabel.setTextFill(Color.WHITE);
        categoryLabel.setTextFill(Color.WHITE);
        courseLabel.setTextFill(Color.WHITE);
        dueDateLabel.setTextFill(Color.WHITE);

        nameField.setMaxWidth(100);
        categoryField.setMaxWidth(100);
        courseField.setMaxWidth(100);
        dueDateField.setMaxWidth(100);

        formGrid.setPadding(new Insets(0, 30, 0, 30));
        formGrid.setHgap(20);
        formGrid.setVgap(15);
        formGrid.setAlignment(Pos.CENTER);

        ColumnConstraints col1 = new ColumnConstraints();
        ColumnConstraints col2 = new ColumnConstraints();
        col1.setHgrow(Priority.NEVER);
        col2.setHgrow(Priority.ALWAYS);
        col1.setMaxWidth(90);
        col2.setMaxWidth(100);

        formGrid.getColumnConstraints().addAll(col1, col2);

        formGrid.add(nameLabel, 0, 0);
        formGrid.add(nameField, 1, 0);

        formGrid.add(categoryLabel, 0, 1);
        formGrid.add(categoryField, 1, 1);

        formGrid.add(courseLabel, 0, 2);
        formGrid.add(courseField, 1, 2);

        formGrid.add(dueDateLabel, 0, 3);
        formGrid.add(dueDateField, 1, 3);
    }


    public TaskEditOverlay(StackPane overlayWrapper, User user) {

        UserCategoryTable uct = new UserCategoryTable();
        categoryField.setItems(FXCollections.observableList(uct.getAllUserCategories(user)));

        vBox.getChildren().addAll(title, formGrid, submit);
        vBox.setAlignment(Pos.TOP_CENTER);
        vBox.setStyle("-fx-padding: 20px 0 0 5px; -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0.5, 0, 0);");

        close.setFitHeight(50);
        close.setFitWidth(50);
        StackPane.setAlignment(close, Pos.TOP_RIGHT);

        this.setStyle("-fx-background-color: #333333; -fx-background-radius: 17;" + "-fx-border-radius: 15; -fx-border-color: black; -fx-border-width: 2;");
        this.setMaxSize(400, 300);
        this.getChildren().addAll(vBox, close);

        close.setOnMouseClicked(e -> {
            overlayWrapper.setVisible(false);
        });

        submit.setOnAction(e -> {
            TasksPane.addNewTask();
        });
    }
}
