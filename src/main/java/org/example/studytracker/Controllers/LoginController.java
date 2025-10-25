package org.example.studytracker.Controllers;

import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.Panes.Login;

public class LoginController {
    public final Login login;

    public LoginController(Login login) {
        this.login = login;
        attachHandlers();
    }

    private void attachHandlers() {
        // When login button is pressed:
        login.getLoginButton().setOnAction(e -> handleLogin());
    }

    private void handleLogin() {
        login.getUsername();
        login.getPassword();

        if (login.getUsername().isEmpty() || login.getPassword().isEmpty()) {
            AlertHelper.showWarning("MISSING FIELD(S)", "Please ensure all fields are filled before submitting.");
        } else if (login.getUsername().equals("Username") || login.getPassword().equals("Password")) {
            System.out.println("Username and password are valid");
        }
        //TODO authenticate login
        else {
            System.out.println("Username and password are invalid");
        }
    }
}
