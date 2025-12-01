
package org.example.studytracker;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import org.example.studytracker.Helpers.SessionManager;
import org.example.studytracker.POJO.*;
import org.example.studytracker.POJO.Priority;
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
    private static Button deleteCategoryButton = new Button("x");

    private static Label courseLabel = new Label("Course: ");
    private static ComboBox<Course> courseField = new ComboBox<>();
    private static Button deleteCourseButton = new Button("x");

    private static Label dueDateLabel = new Label("Due Date: ");
    private static DatePicker dueDateField = new DatePicker();

    private static Label weightLabel = new Label("Weight: ");
    private static TextField weightField = new TextField();

    private static Label priorityLabel = new Label("Priority: ");
    private static ComboBox<Priority> priorityField = new ComboBox<>();

    private static GridPane formGrid = new GridPane();

    public static Button submit = new Button("save");

    private static TextField newCategoryField = new TextField();
    private static Label newCategoryLabel = new Label("New Category: ");

    private static TextField newCourseCodeField = new TextField();
    private static Label newCourseCodeLabel = new Label("Course ID: ");

    private static TextField newCourseNameField = new TextField();
    private static Label newCourseNameLabel = new Label("Course Name: ");

    private static ComboBox<Instructor> courseInstructorField = new ComboBox<>();
    private static Label courseInstructorLabel = new Label("Instructor: ");
    private static Button deleteInstructorButton = new Button("x");

    private static TextField newInstructorField = new TextField();
    private static Label newInstructorLabel = new Label("New Instructor: ");

    public static String function = new String("add");
    public static Task editing;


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
        weightLabel.setTextFill(Color.WHITE);
        priorityLabel.setTextFill(Color.WHITE);

        nameField.setMaxWidth(100);
        categoryField.setMaxWidth(100);
        courseField.setMaxWidth(100);
        dueDateField.setMaxWidth(100);
        priorityField.setMaxWidth(100);
        newCategoryField.setMaxWidth(100);
        newInstructorField.setMaxWidth(100);

        formGrid.setPadding(new Insets(0, 30, 0, 30));
        formGrid.setHgap(20);
        formGrid.setVgap(15);
        formGrid.setAlignment(Pos.CENTER);

        ColumnConstraints col1 = new ColumnConstraints();
        ColumnConstraints col2 = new ColumnConstraints();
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
        formGrid.add(deleteCategoryButton, 2, 1);
        deleteCategoryButton.setVisible(false);

        formGrid.add(courseLabel, 0, 2);
        formGrid.add(courseField, 1, 2);
        formGrid.add(deleteCourseButton, 2, 2);
        deleteCourseButton.setVisible(false);

        formGrid.add(dueDateLabel, 0, 3);
        formGrid.add(dueDateField, 1, 3);

        formGrid.add(weightLabel, 0, 4);
        formGrid.add(weightField, 1, 4);

        formGrid.add(priorityLabel, 0, 5);
        formGrid.add(priorityField, 1, 5);

        dueDateField.setEditable(false);
        dueDateField.setPromptText("Use -->");
    }


    // Main method
    public TaskEditOverlay(StackPane overlayWrapper, User user) {

        clearAll();
        addNewTask();
        resetSubmitButtonBinding();
        resetSubmitButton();

        function = "add";
        editing = null;

        UserCategoryTable userCategoryTable = new UserCategoryTable();
        categoryField.setItems(FXCollections.observableList(userCategoryTable.getAllUserCategories(user)));
        categoryField.setVisibleRowCount(5);

        categoryField.getItems().add(new Category(-1, "+ Add new category"));
        categoryField.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && newVal.getCatId() == -1) {
                // Clear existing fields
                formGrid.getChildren().clear();
                title.setText("Add New Category");

                formGrid.add(newCategoryLabel, 0, 0);
                formGrid.add(newCategoryField, 1, 0);

                //disable if any field null
                submit.disableProperty().unbind();
                submit.disableProperty().bind(
                        newCategoryField.textProperty().isEmpty()
                );


                // Add Category Button
                submit.setOnAction(e -> {
                    System.out.println("added new category");
                    CategoryTable categoryTable = new CategoryTable();
                    Category newCategory = new Category(newCategoryField.getText());
                    categoryTable.addCategory(newCategory);

                    userCategoryTable.addUserCategory((new UserCategory(user.getId(), categoryTable.getCategory(newCategoryField.getText()).getCatId())));
                    categoryField.getSelectionModel().clearSelection();

                    categoryField.getItems().clear();
                    categoryField.getItems().addAll(userCategoryTable.getAllUserCategories(user));
                    categoryField.getItems().add(new Category(-1, "+ Add new category"));

                    newCategoryField.setText("");
                    resetSubmitButtonBinding();
                    addNewTask();
                    resetSubmitButton();
                });
            } else {

                deleteCategoryButton.setVisible(true);

                deleteCategoryButton.setOnAction(e -> {
                    userCategoryTable.deleteUserCategory(user.getId() , categoryField.getValue().getCatId());

                    categoryField.getSelectionModel().clearSelection();
                    categoryField.getItems().clear();
                    categoryField.getItems().addAll(userCategoryTable.getAllUserCategories(user));
                    categoryField.getItems().add(new Category(-1, "+ Add new category"));
                    deleteCategoryButton.setVisible(false);
                });

            }
        });


        UserCourseTable userCourseTable = new UserCourseTable();
        courseField.setItems(FXCollections.observableList(userCourseTable.getAllUserCourses(user)));
        courseField.setVisibleRowCount(5);

        courseField.getItems().add(new Course(-1, "+ Add new course","-1",-1));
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
                formGrid.add(deleteInstructorButton, 2, 2);
                deleteInstructorButton.setVisible(false);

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
                        submit.disableProperty().unbind();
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
                            newInstructorField.setText("");


                            formGrid.getChildren().clear();

                            title.setText("Add New Course");

                            formGrid.add(newCourseCodeLabel, 0, 0);
                            formGrid.add(newCourseCodeField, 1, 0);

                            formGrid.add(newCourseNameLabel, 0, 1);
                            formGrid.add(newCourseNameField, 1, 1);

                            formGrid.add(courseInstructorLabel, 0, 2);
                            formGrid.add(courseInstructorField, 1, 2);
                            formGrid.add(deleteInstructorButton, 2, 2);
                            deleteInstructorButton.setVisible(false);

                            courseInstructorField.getSelectionModel().clearSelection();
                            courseInstructorField.getItems().clear();
                            courseInstructorField.getItems().addAll(userInstructorTable.getAllUserInstructors(user));
//                            courseInstructorField.setItems(FXCollections.observableList(userInstructorTable.getAllUserInstructors(user)));
                            courseInstructorField.getItems().add(new Instructor(-1, "+ Add New Instructor"));

//                            resetSubmitButtonBinding();
                            //disable if any field null
                            submit.disableProperty().bind(
                                    newCourseCodeField.textProperty().isEmpty()
                                            .or(newCourseNameField.textProperty().isEmpty())
                                            .or(courseInstructorField.valueProperty().isNull())
                            );

                            submit.setOnAction(e1 -> {
                                System.out.println("added new course");
                                courseField.getSelectionModel().clearSelection();

                                CourseTable courseTable = new CourseTable();
                                Course newCourse = new Course(newCourseCodeField.getText(), newCourseNameField.getText(), courseInstructorField.getValue().getId());
                                courseTable.addCourse(newCourse);
                                userCourseTable.addUserCourse(new UserCourse(user.getId(), courseTable.getCourse(newCourseCodeField.getText(), courseInstructorField.getValue().getId()).getCourseId()));

                                newCourseCodeField.setText("");
                                newCourseNameField.setText("");
                                courseInstructorField.setValue(null);
                                courseField.getSelectionModel().clearSelection();
                                courseField.getItems().clear();
                                courseField.getItems().addAll(userCourseTable.getAllUserCourses(user));
                                courseField.getItems().add(new Course(-1, "+ Add new course","-1",-1));
                                addNewTask();
                                resetSubmitButtonBinding();
                                resetSubmitButton();

                            });
                        });
                    } else {

                        deleteInstructorButton.setVisible(true);

                        deleteInstructorButton.setOnAction(e -> {
                            userInstructorTable.deleteUserInstructor(user.getId() , courseInstructorField.getValue().getId());

                            courseInstructorField.getSelectionModel().clearSelection();
                            courseInstructorField.getItems().clear();
                            courseInstructorField.getItems().addAll(userInstructorTable.getAllUserInstructors(user));
                            courseInstructorField.getItems().add(new Instructor(-1, "+ Add New Instructor"));

                            deleteInstructorButton.setVisible(false);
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
                    Course newCourse = new Course(newCourseCodeField.getText(), newCourseNameField.getText(), courseInstructorField.getValue().getId());
                    courseTable.addCourse(newCourse);
                    userCourseTable.addUserCourse(new UserCourse(user.getId(), courseTable.getCourse(newCourseCodeField.getText(), courseInstructorField.getValue().getId()).getCourseId()));

                    newCourseCodeField.setText("");
                    newCourseNameField.setText("");
                    courseInstructorField.setValue(null);
                    courseField.getSelectionModel().clearSelection();
                    courseField.getItems().clear();
                    courseField.getItems().addAll(userCourseTable.getAllUserCourses(user));
                    courseField.getItems().add(new Course(-1, "+ Add new course","-1",-1));
                    addNewTask();
                    resetSubmitButtonBinding();
                    resetSubmitButton();

                });
            } else {

                deleteCourseButton.setVisible(true);

                deleteCourseButton.setOnAction(e -> {
                    System.out.println("button clicked");
                    userCourseTable.deleteUserCourses(user.getId() , courseField.getValue().getCourseId());

                    courseField.getSelectionModel().clearSelection();
                    courseField.getItems().clear();
                    courseField.getItems().addAll(userCourseTable.getAllUserCourses(user));
                    courseField.getItems().add(new Course(-1, "+ Add new course","-1",-1));
                    deleteCourseButton.setVisible(false);
                });


            }
        });

        PriorityTable priorityTable = new PriorityTable();
        priorityField.setItems(FXCollections.observableList(priorityTable.getAllPriorities()));
        priorityField.setVisibleRowCount(5);

        vBox.getChildren().addAll(title, formGrid, submit);
        vBox.setAlignment(Pos.TOP_CENTER);
        vBox.setStyle("-fx-padding: 20px 0 0 5px; -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 10, 0.5, 0, 0);");

        close.setFitHeight(50);
        close.setFitWidth(50);
        StackPane.setAlignment(close, Pos.TOP_RIGHT);

        this.setStyle("-fx-background-color: #333333; -fx-background-radius: 17;" + "-fx-border-radius: 15; -fx-border-color: black; -fx-border-width: 2;");
        this.setMaxSize(400, 400);
        this.getChildren().addAll(vBox, close);

        close.setOnMouseClicked(e -> {
            overlayWrapper.setVisible(false);

            clearAll();
            addNewTask();
            resetSubmitButtonBinding();
            resetSubmitButton();

            function = "add";
            editing = null;
        });

        //disable if any empty
        resetSubmitButtonBinding();
    }

    public static void clearAll() {
        nameField.clear();

        categoryField.setValue(null);
        newCategoryField.clear();

        courseField.setValue(null);
        newCourseNameField.clear();
        newCourseCodeField.clear();
        courseInstructorField.setValue(null);

        newInstructorField.clear();

        dueDateField.setValue(null);
        weightField.clear();
        priorityField.setValue(null);

        deleteCourseButton.setVisible(false);
        deleteCategoryButton.setVisible(false);
    }

    public static void resetSubmitButtonBinding() {
        submit.disableProperty().unbind();

        submit.disableProperty().bind(
                nameField.textProperty().isEmpty()
                        .or(categoryField.valueProperty().isNull())
                        .or(courseField.valueProperty().isNull())
                        .or(dueDateField.valueProperty().isNull())
                        .or(weightField.textProperty().isEmpty())
                        .or(priorityField.valueProperty().isNull())
                        .or(weightField.textProperty().isEmpty())
        );
    }

    public static void resetSubmitButton() {

        submit.setOnAction(e -> {

            TaskTable taskTable = new TaskTable();

            if (function.equals("update")) {

                editing.setCategoryID(categoryField.getValue().getCatId());
                editing.setCourseID(courseField.getValue().getCourseId());
                editing.setTaskName(nameField.getText());
                editing.setDueDate(dueDateField.getValue());
                editing.setPriorityId(priorityField.getValue().getPriorityId());
                editing.setWeight(Integer.parseInt(weightField.getText()));
                taskTable.updateTask(editing);
                TasksPane.displayAllTask();
                function = "add";
                editing = null;
            } else {
                Task task = new Task(SessionManager.getCurrentUser().getId(), categoryField.getValue().getCatId(), courseField.getValue().getCourseId(), nameField.getText(), dueDateField.getValue(), priorityField.getValue().getPriorityId(), Integer.parseInt(weightField.getText()));
                taskTable.addTask(task);
                TasksPane.displayAllTask();
            }

            clearAll();
        });

    }

    public static TextField getNameField() {
        return nameField;
    }
    public static ComboBox<Category> getCategoryField() {
        return categoryField;
    }
    public static ComboBox<Course> getCourseField() {
        return courseField;
    }
    public static DatePicker getDueDateField() {
        return dueDateField;
    }
    public static TextField getWeightField() {
        return weightField;
    }
    public static ComboBox<Priority> getPriorityField() {
        return priorityField;
    }
}
