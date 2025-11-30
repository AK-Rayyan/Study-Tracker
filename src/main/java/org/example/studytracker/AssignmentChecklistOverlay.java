package org.example.studytracker;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.util.List;

public class AssignmentChecklistOverlay extends StackPane {

    private final VBox contentBox = new VBox(20); // Main container
    private final Label title = new Label("Assignments Checklist");
    private final ImageView closeIcon = new ImageView(new Image("close.png"));
    private final ScrollPane scrollPane = new ScrollPane();

    // Placeholders
    private final List<String> pastDueTasks = List.of("Math HW", "JavaFX Project");
    private final List<String> todayTasks = List.of("Study for Test", "Lab Assignment");
    private final List<String> upcomingTasks = List.of("Presentation", "Final Exam");

    public AssignmentChecklistOverlay(StackPane overlayWrapper) {

        // Overlay Styling
        this.setStyle("-fx-background-color: #333333; -fx-background-radius: 17;");
        this.setMaxSize(450, 400);
        this.setPadding(new Insets(15));

        // Title
        title.setFont(new Font("Arial", 20));
        title.setTextFill(Color.WHITE);
        StackPane.setAlignment(title, Pos.TOP_CENTER);

        // Close Button
        closeIcon.setFitHeight(35);
        closeIcon.setFitWidth(35);
        StackPane.setAlignment(closeIcon, Pos.TOP_RIGHT);
        closeIcon.setOnMouseClicked(e -> overlayWrapper.setVisible(false));

        // Scrollable Checklist
        VBox assignmentsList = new VBox(15);
        assignmentsList.setPadding(new Insets(10));

        assignmentsList.getChildren().add(createSection("Past Due", pastDueTasks));
        assignmentsList.getChildren().add(createSection("Today", todayTasks));
        assignmentsList.getChildren().add(createSection("Upcoming", upcomingTasks));

        scrollPane.setContent(assignmentsList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent;");

        // Layout
        contentBox.getChildren().addAll(title, scrollPane);
        contentBox.setAlignment(Pos.TOP_CENTER);

        this.getChildren().addAll(contentBox, closeIcon);
    }

    // Method for making a checklist section
    private VBox createSection(String sectionTitle, List<String> tasks) {
        Label label = new Label(sectionTitle);
        label.setTextFill(Color.WHITE);
        label.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");

        VBox sectionBox = new VBox(8);
        sectionBox.getChildren().add(label);

        for (String task : tasks) {
            CheckBox cb = new CheckBox(task);
            cb.setTextFill(Color.LIGHTGRAY);
            sectionBox.getChildren().add(cb);
        }

        return sectionBox;
    }
}
