package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.Helpers.SessionManager;
import org.example.studytracker.POJO.User;
import org.example.studytracker.POJO.UserCategory;
import org.example.studytracker.Scenes.HomeScene;
import org.example.studytracker.Scenes.LoginScene;
import org.example.studytracker.Tables.UserCategoryTable;
import org.example.studytracker.Tables.UserTable;

import java.util.ArrayList;

public class SignUpPane extends BorderPane {

    private static GridPane pane = new GridPane();
    private static ArrayList<TextField> fields = new ArrayList<>();

    private static Text title = new Text("Study Tracker");

    private static Label userLabel = new Label("Username: ");
    private static TextField username = new TextField();

    private static Label emailLabel = new Label("Email: ");
    private static TextField email = new TextField();

    private static Label passLabel = new Label("Password: ");
    private static TextField password = new TextField();

    private static Label confirmPassLabel = new Label("Confirm Password: ");
    private static TextField confirmPass = new TextField();

    private static Label errorLabel = new Label("");

    private static Button create = new Button("Sign Up");

    private static boolean empty = true;

    static {

        title.setFont(Font.font("Arial", FontWeight.BOLD, 60));
        title.setTextAlignment(TextAlignment.CENTER);

        username.setMaxWidth(150);
        email.setMaxWidth(150);
        password.setMaxWidth(150);
        confirmPass.setMaxWidth(150);

        fields.add(username);
        fields.add(email);
        fields.add(password);
        fields.add(confirmPass);

        errorLabel.setFont(Font.font("Arial",10));
        errorLabel.setTextFill(Color.RED);
        errorLabel.setAlignment(Pos.CENTER);

        pane.setPadding(new Insets(5));
        pane.setHgap(10);
        pane.setVgap(10);
        pane.setAlignment(Pos.CENTER);

        ColumnConstraints col1 = new ColumnConstraints();
        ColumnConstraints col2 = new ColumnConstraints();
        col1.setPercentWidth(30);
        col2.setPercentWidth(70);

        pane.getColumnConstraints().addAll(col1, col2);

        pane.add(userLabel, 0, 0);
        pane.add(username, 1, 0);

        pane.add(emailLabel, 0, 1);
        pane.add(email, 1, 1);

        pane.add(passLabel, 0, 2);
        pane.add(password, 1, 2);

        pane.add(confirmPassLabel, 0, 3);
        pane.add(confirmPass, 1, 3);

        pane.add(create, 1, 4);
        pane.add(errorLabel, 1, 5);

        pane.setMaxSize(400, 350);
        pane.setAlignment(Pos.CENTER);
    }


    public SignUpPane() {

        VBox vbox = new VBox(50);
        vbox.getChildren().addAll(title, pane);
        vbox.setAlignment(Pos.CENTER);

        setCenter(vbox);
        UserTable userInfo = new UserTable();

        create.setOnAction(e -> {


            for(TextField field : fields) {
                if (field.getText().isEmpty()) {
//                    errorLabel.setText("Please ensure all fields are filled before submitting.");
                    empty = true;
                    field.setBorder(Border.stroke(Color.RED));
                } else {
                    empty = false;
                    field.setBorder(Border.EMPTY);
                    errorLabel.setText("");
                }
            }

            if (empty) {
                AlertHelper.showWarning("MISSING FIELD(S)", "Please ensure all fields are filled before submitting.");
            } else {
                if (!(password.getText().equals(confirmPass.getText()))) {
                    AlertHelper.showWarning("Different Passwords", "Passwords don't match... -_-");
//                        errorLabel.setText("Passwords don't match... -_-");
                } else {
                    User user = new User(username.getText(), email.getText(), password.getText());
                    userInfo.addUser(user);

                    SessionManager.login(user);

                    UserCategoryTable uct = new UserCategoryTable();
                    for (int i = 0; i <= 6; i++) {
                        uct.addUserCategory(new UserCategory(userInfo.getUser(username.getText()).getId(), (i+1)));
                    }

                    System.out.println("User Signed Up");
                }
            }

        });

        this.setOnKeyPressed(e -> {
            if(e.getCode() == KeyCode.ESCAPE) {
                HelloApplication.mainStage.setScene(new LoginScene());
            }
        });

    }

}
