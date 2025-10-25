package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import org.w3c.dom.ls.LSOutput;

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



        //App Title
        Text title = new Text("Study Tracker");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 60));
        title.setTextAlignment(TextAlignment.CENTER);
        //Hbox to contain title
        HBox titleBox = new HBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(225,0,75,0));


        //Login TextField & Label
        usernameField.setPromptText("Enter Username Here");
        Label usernameLabel = new Label("Username  ");
        usernameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        //Login Hbox
        HBox loginBox = new HBox(usernameLabel, usernameField);
        loginBox.setAlignment(Pos.CENTER);


        //Password TextField & Label
        passwordField.setPromptText("Enter Password Here");
        Label passwordLabel = new Label("Password  ");
        passwordLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        HBox passwordBox = new HBox(passwordLabel, passwordField);
        passwordBox.setAlignment(Pos.CENTER);

        //Login button
        loginButton.setFont(Font.font("Arial", FontWeight.BOLD, 15));



        VBox credBox = new VBox(loginBox,passwordBox,loginButton);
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
