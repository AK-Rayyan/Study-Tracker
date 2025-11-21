package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import org.example.studytracker.POJO.Task;
import java.util.Date;


public class CategoriesPane extends BorderPane {

    private static final Label heading = new Label("Task");
    private static final Button addCards = new Button("+");
    public static final FlowPane cardsDisplay = new FlowPane(Orientation.HORIZONTAL,20, 20);

    private static int counter = 0;


    static {
        heading.setFont(Font.font(28));

        Task cardExample = new Task(1, 1, "MAD102", "Example Task", new Date(), false);

        addCards.setPadding(new Insets(20));
        addCards.setPrefSize(200, 150);
        addCards.setStyle("-fx-background-color: lightgray; -fx-background-radius: 15;"
                + "-fx-border-radius: 15; -fx-border-color: gray;");

        cardsDisplay.setPadding(new Insets(40, 40, 40, 40));

        cardsDisplay.getChildren().addAll(cardExample, addCards);
    }

    public CategoriesPane() {

        VBox mainPage = new VBox(20);
        mainPage.setPadding(new Insets(30));
        mainPage.getChildren().addAll(heading, cardsDisplay);

        ScrollPane scroll = new ScrollPane();
        scroll.setContent(mainPage);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);

        addCards.setOnAction(e -> {
            counter++;

            Task newCard = new Task(1, 1, "MAD102", "Quiz 3", new Date(), false);
            newCard.getChildren().addAll(new Label(String.valueOf(counter)));


            cardsDisplay.getChildren().remove(addCards);
            cardsDisplay.getChildren().addAll(newCard, addCards);


        }); // end of button function

        setCenter(scroll);
    }
}
