
package org.example.studytracker;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.layout.Priority;
import javafx.scene.paint.Color;
import org.example.studytracker.POJO.*;
import org.example.studytracker.Panes.TasksPane;
import org.example.studytracker.Tables.*;

public class TaskEditOverlay extends StackPane {

    private static VBox vBox = new VBox(20);
    private static Label title = new Label("");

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

    private static TextField newCategoryField = new TextField();
    private static Label newCategoryLabel = new Label("New Category: ");

    private static TextField newCourseCodeField = new TextField();
    private static Label newCourseCodeLabel = new Label("Course ID: ");

    private static TextField newCourseNameField = new TextField();
    private static Label newCourseNameLabel = new Label("Course Name: ");

    private static ComboBox<Instructor> courseInstructorField = new ComboBox<>();
    private static Label courseInstructorLabel = new Label("Instructor: ");

    private static TextField newInstructorField = new TextField();
    private static Label newInstructorLabel = new Label("New Instructor: ");


    static {
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-padding: 20px 0 0 0;");
        nameLabel.setTextFill(Color.WHITE);
        categoryLabel.setTextFill(Color.WHITE);
        courseLabel.setTextFill(Color.WHITE);
        dueDateLabel.setTextFill(Color.WHITE);
        newCategoryLabel.setTextFill(Color.WHITE);
        newCourseCodeLabel.setTextFill(Color.WHITE);
        newCourseNameLabel.setTextFill(Color.WHITE);
        courseInstructorLabel.setTextFill(Color.WHITE);
        newInstructorLabel.setTextFill(Color.WHITE);

        nameField.setMaxWidth(100);
        categoryField.setMaxWidth(100);
        courseField.setMaxWidth(100);
        dueDateField.setMaxWidth(100);
        newCategoryField.setMaxWidth(100);

        newInstructorField.setMaxWidth(100);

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
    }

    // Add Task Method
    public static void addNewTask() {
        formGrid.getChildren().clear();
        title.setText("Add new task");

        formGrid.add(nameLabel, 0, 0);
        formGrid.add(nameField, 1, 0);

        formGrid.add(categoryLabel, 0, 1);
        formGrid.add(categoryField, 1, 1);

        formGrid.add(courseLabel, 0, 2);
        formGrid.add(courseField, 1, 2);

        formGrid.add(dueDateLabel, 0, 3);
        formGrid.add(dueDateField, 1, 3);
        dueDateField.setEditable(false);
        dueDateField.setPromptText("Use -->");


        //disable if any empty
        submit.disableProperty().bind(
                                nameField.textProperty().isEmpty()
                                .or(categoryField.valueProperty().isNull())
                                .or(courseField.valueProperty().isNull()
                                .or(dueDateField.valueProperty().isNull()))
        );

        submit.setOnAction(e -> {
            TasksPane.addNewTask();
        });
    }



    // Main method
    public TaskEditOverlay(StackPane overlayWrapper, User user) {

        addNewTask();

        UserCategoryTable userCategoryTable = new UserCategoryTable();
        categoryField.setItems(FXCollections.observableList(userCategoryTable.getAllUserCategories(user)));
        categoryField.setVisibleRowCount(5);

        categoryField.getItems().add(new Category(-1, "+ Add new category"));
        //Add new Category
        categoryField.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && newVal.getCatId() == -1) {
                // Clear existing fields
                formGrid.getChildren().clear();
                title.setText("Add New Category");

                formGrid.add(newCategoryLabel, 0, 0);
                formGrid.add(newCategoryField, 1, 0);

                //disable if any field null
                submit.disableProperty().bind(
                        newCategoryField.textProperty().isEmpty()
                );

                // Add Category Button
                submit.setOnAction(e -> {
                    System.out.println("added new category");
                    CategoryTable categoryTable = new CategoryTable();
                    Category newCategory = new Category(newCategoryField.getText());
                    categoryTable.addCategory(newCategory);
                    System.out.println(categoryTable.getCategory(newCategoryField.getText()).getCatId());

                    userCategoryTable.addUserCategory((new UserCategory(user.getId(), categoryTable.getCategory(newCategoryField.getText()).getCatId())));
                    categoryField.getSelectionModel().clearSelection();

                    categoryField.getItems().clear();
                    categoryField.getItems().addAll(userCategoryTable.getAllUserCategories(user));
                    categoryField.getItems().add(new Category(-1, "+ Add new category"));

                    addNewTask();
                });
            }
        });


        UserCourseTable userCourseTable = new UserCourseTable();
        courseField.setItems(FXCollections.observableList(userCourseTable.getAllUserCourses(user)));
        courseField.setVisibleRowCount(5);

        courseField.getItems().add(new Course(-1, "+ Add new course","-1",-1));
        //Add New Course
        courseField.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && newVal.getCourseId() == -1) {
                // Clear existing fields
                formGrid.getChildren().clear();
                title.setText("Add New Course");

                formGrid.add(newCourseCodeLabel, 0, 0);
                formGrid.add(newCourseCodeField, 1, 0);

                formGrid.add(newCourseNameLabel, 0, 1);
                formGrid.add(newCourseNameField, 1, 1);

                formGrid.add(courseInstructorLabel, 0, 2);
                formGrid.add(courseInstructorField, 1, 2);

                UserInstructorTable userInstructorTable = new UserInstructorTable();
                courseInstructorField.setItems(FXCollections.observableList(userInstructorTable.getAllUserInstructors(user)));
                courseInstructorField.setVisibleRowCount(5);

                courseInstructorField.getItems().add(new Instructor(-1, "+ Add New Instructor"));
                // Add New Instructor
                courseInstructorField.valueProperty().addListener((obs1, oldVal1, newVal1) -> {
                    if (newVal1 != null && newVal1.getId() == -1) {
                        // Clear existing fields
                        formGrid.getChildren().clear();
                        title.setText("Add New Instructor");

                        formGrid.add(newInstructorLabel, 0, 0);
                        formGrid.add(newInstructorField, 1, 0);

                        //disable if any field null
                        submit.disableProperty().bind(
                                newInstructorField.textProperty().isEmpty()
                        );

                        // Adds New Instructor
                        submit.setOnAction(e -> {
                            System.out.println("added new Instructor");
                            courseInstructorField.getSelectionModel().clearSelection();

                            InstructorTable instructorTable = new InstructorTable();
                            Instructor newInstructor = new Instructor(newInstructorField.getText());
                            instructorTable.addInstructor(newInstructor);

                            userInstructorTable.addUserInstructor(new UserInstructor(user.getId(), instructorTable.getInstructor(newInstructorField.getText()).getId()));

                            courseInstructorField.getSelectionModel().clearSelection();
                            courseInstructorField.getItems().clear();
                            courseInstructorField.getItems().addAll(userInstructorTable.getAllUserInstructors(user));
                            courseInstructorField.getItems().add(new Instructor(-1, "+ Add New Instructor"));
                            addNewTask();
                        });
                    }
                });

                //disable if any field null
                submit.disableProperty().bind(
                        newCourseCodeField.textProperty().isEmpty()
                                .or(newCourseNameField.textProperty().isEmpty())
                                .or(courseInstructorField.valueProperty().isNull())
                );


                // Add course button
                submit.setOnAction(e -> {
                    System.out.println("added new course");
                    courseField.getSelectionModel().clearSelection();

                    CourseTable courseTable = new CourseTable();
                    System.out.println("before course");
                    Course newCourse = new Course(newCourseCodeField.getText(), newCourseNameField.getText(), courseInstructorField.getValue().getId());
                    courseTable.addCourse(newCourse);

                    System.out.println("before user course");
                    userCourseTable.addUserCourse(new UserCourse(user.getId(), courseTable.getCourse(newCourseCodeField.getText(), courseInstructorField.getValue().getId()).getCourseId()));
                    System.out.println(courseTable.getCourse(newCourseCodeField.getText(), courseInstructorField.getValue().getId()).getCourseId());

                    courseField.getSelectionModel().clearSelection();
                    courseField.getItems().clear();
                    courseField.getItems().addAll(userCourseTable.getAllUserCourses(user));
                    courseField.getItems().add(new Course(-1, "+ Add new course","-1",-1));
                    addNewTask();
                });
            }
        });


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
            addNewTask();
        });
    }
}
