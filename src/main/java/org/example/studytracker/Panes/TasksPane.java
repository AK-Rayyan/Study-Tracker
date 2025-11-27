package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.TaskEditOverlay;

import java.util.Date;



public class TasksPane extends StackPane {

    private static final Label heading = new Label("Task");
    private static final Button addCards = new Button("+");
    public static final FlowPane cardsDisplay = new FlowPane(Orientation.HORIZONTAL,20, 20);
    public static final StackPane overlayWrapper = new StackPane();

    private static int counter = 0;


    static {
        overlayWrapper.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
        overlayWrapper.setVisible(false);


        heading.setFont(Font.font(28));

        Task cardExample = new Task(1, 1, "MAD102", "Example Task", new Date(), 1 , false, 25);

        addCards.setPadding(new Insets(20));
        addCards.setPrefSize(200, 150);
        addCards.setStyle("-fx-background-color: lightgray; -fx-background-radius: 15;"
                + "-fx-border-radius: 15; -fx-border-color: gray;");

        cardsDisplay.setPadding(new Insets(40, 40, 40, 40));

        cardsDisplay.getChildren().addAll(cardExample, addCards);
    }

    public TasksPane() {

        TaskEditOverlay taskOverlay = new TaskEditOverlay(overlayWrapper, HelloApplication.user);
        overlayWrapper.getChildren().add(taskOverlay);

        VBox mainPage = new VBox(20);
        mainPage.setPadding(new Insets(30));
        mainPage.getChildren().addAll(heading, cardsDisplay);

        ScrollPane scroll = new ScrollPane();
        scroll.setContent(mainPage);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);

        addCards.setOnAction(e -> {
            overlayWrapper.setVisible(true);
        });

        this.getChildren().addAll(scroll, overlayWrapper);
    }

    public static void addNewTask() {
        counter++;

        Task newCard = new Task(1, 1, "MAD102", "Example Task", new Date(), 1 , false, 25);
        newCard.getChildren().addAll(new Label(String.valueOf(counter)));

        cardsDisplay.getChildren().remove(addCards);
        cardsDisplay.getChildren().addAll(newCard, addCards);

        overlayWrapper.setVisible(false);
    }
}
