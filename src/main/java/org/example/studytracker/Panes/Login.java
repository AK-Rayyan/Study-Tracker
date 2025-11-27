package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.Helpers.SessionManager;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Scenes.HomeScene;
import org.example.studytracker.Scenes.SettingsScene;
import org.example.studytracker.Scenes.SignUpScene;
import org.example.studytracker.Tables.UserTable;

/**
 * Log-in page
 *
 */
public class Login extends VBox {


    //variables
    private final TextField usernameField = new TextField();
    private final PasswordField passwordField = new PasswordField();
    private final Button loginButton = new Button("Login");

    public Login() {


        this.setBackground(Background.fill(Color.BLACK));

        //App Title
        Text title = new Text("Study Tracker");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 60));
        title.setFill(Color.WHITE);
        title.setTextAlignment(TextAlignment.CENTER);
        //Hbox to contain title
        HBox titleBox = new HBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(225,0,75,0));


        //Login TextField & Label
        usernameField.setPromptText("Enter Username Here");
        Label usernameLabel = new Label("Username  ");
        usernameLabel.setTextFill(Color.WHITE);
        usernameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        //Login Hbox
        HBox loginBox = new HBox(usernameLabel, usernameField);
        loginBox.setAlignment(Pos.CENTER);


        //Password TextField & Label
        passwordField.setPromptText("Enter Password Here");
        Label passwordLabel = new Label("Password  ");
        passwordLabel.setTextFill(Color.WHITE);
        passwordLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        HBox passwordBox = new HBox(passwordLabel, passwordField);
        passwordBox.setAlignment(Pos.CENTER);

        //Login button
        loginButton.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        //Sign Up TextFlow
        Text signUpText = new Text("Don't have an account yet?");
        Text signUpText2 = new Text(" Click here to Sign Up!");
        signUpText.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        signUpText2.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        signUpText.setFill(Color.WHITE);
        signUpText2.setFill(Color.BLUE);


        TextFlow signUpTf = new TextFlow(signUpText, signUpText2);
        signUpTf.setTextAlignment(TextAlignment.CENTER);



        signUpTf.setOnMouseEntered(event -> {
            signUpText2.setUnderline(true);
        });

        signUpTf.setOnMouseExited(event -> {
            signUpText2.setUnderline(false);
        });

        signUpTf.setOnMouseClicked(e -> {
            HelloApplication.mainStage.setScene(new SignUpScene());
        });

        VBox credBox = new VBox(loginBox,passwordBox,loginButton, signUpTf);
        credBox.setAlignment(Pos.CENTER);
        credBox.setSpacing(10);


        //Add nodes to Vbox
        this.getChildren().addAll(titleBox,credBox);


        // Login action
        loginButton.setOnAction(e -> {

            UserTable userInfo = new UserTable();

            try {
                User user = userInfo.getUser(usernameField.getText());

                if (usernameField.getText().isEmpty() || passwordField.getText().isEmpty()) {
                    AlertHelper.showWarning("MISSING FIELD(S)", "Please ensure all fields are filled before submitting...");
                }

                else if (!(user.getPassword().equals(passwordField.getText()))) {
                    AlertHelper.showWarning("INVALID USERNAME OR PASSWORD", "Please re-enter the information...");
                }

                else {
                    System.out.println("Successfully Logged In");
                    HelloApplication.mainStage.setScene(new SettingsScene());
                    SessionManager.login(user);

                }
            } catch (Exception ex) {
                AlertHelper.showWarning("INVALID USERNAME OR PASSWORD", "Please re-enter the information...");
            }
        }); //Login button ends
    }
}
