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
import org.example.studytracker.Scenes.SignUpScene;

/**
 * Log-in page
 *
 */
public class Login extends VBox {


    //variables
    private final TextField usernameField = new TextField();
    private final PasswordField passwordField = new PasswordField();
    private final Button loginButton = new Button("Login");

    public Login(Stage stage) {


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
            stage.setScene(new SignUpScene());
        });



        VBox credBox = new VBox(loginBox,passwordBox,loginButton, signUpTf);
        credBox.setAlignment(Pos.CENTER);
        credBox.setSpacing(10);


        //Add nodes to Vbox
        this.getChildren().addAll(titleBox,credBox);


    }
    //getters
    public String getUsername() {
        return usernameField.getText();
    }

    public String getPassword() {
        return passwordField.getText();
    }

    public Button getLoginButton() {
        return loginButton;
    }


}
