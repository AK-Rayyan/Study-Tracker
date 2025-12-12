package org.example.studytracker.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;

import javafx.scene.layout.*;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.Helpers.ControlCenter;
import org.example.studytracker.Helpers.SessionManager;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Tables.UserTable;

public class UserInfoSettings extends BorderPane {

    private Button updateUserBtn, updateEmailBtn, updatePasswordBtn;

    private TextField usernameField, emailField;
    private PasswordField passwordField, confirmPasswordField;
    private Button saveBtn;
    private final ControlCenter controlCenter;

    // Layouts for dynamic fields
    private VBox fieldContainer;

    public UserInfoSettings(ControlCenter controlCenter) {
        this.controlCenter = controlCenter;
        createUI();
    }

    private void createUI() {
        // Title
        Label title = new Label("Update Account Information");

        // buttnos
        updateUserBtn = new Button("Update Username");
        updateEmailBtn = new Button("Update Email");
        updatePasswordBtn = new Button("Update Password");

        HBox buttonBox = new HBox(10, updateUserBtn, updateEmailBtn, updatePasswordBtn);
        buttonBox.setAlignment(Pos.CENTER);

        // Field container
        fieldContainer = new VBox(10);
        fieldContainer.setAlignment(Pos.CENTER);

        // Add nodes to main container
        VBox mainBox = new VBox(20, title, buttonBox, fieldContainer);
        mainBox.setPadding(new Insets(20));
        mainBox.setAlignment(Pos.CENTER);

        this.setCenter(mainBox);

        //button actions

        updateUserBtn.setOnAction(e -> showUsernameFields());
        updateEmailBtn.setOnAction(e -> showEmailFields());
        updatePasswordBtn.setOnAction(e -> showPasswordFields());
    }


    private void showUsernameFields() {
        fieldContainer.getChildren().clear();

        usernameField = new TextField();
        usernameField.setPromptText("Enter new username");

        saveBtn = new Button("Save Username");
        saveBtn.setOnAction(e -> handleSaveUsername());

        fieldContainer.getChildren().addAll(usernameField, saveBtn);
    }

    private void showEmailFields() {
        fieldContainer.getChildren().clear();

        emailField = new TextField();
        emailField.setPromptText("Enter new email");

        saveBtn = new Button("Save Email");
        saveBtn.setOnAction(e -> handleSaveEmail());

        fieldContainer.getChildren().addAll(emailField, saveBtn);
    }

    private void showPasswordFields() {
        fieldContainer.getChildren().clear();

        passwordField = new PasswordField();
        passwordField.setPromptText("Enter new password");

        confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm new password");

        saveBtn = new Button("Save Password");
        saveBtn.setOnAction(e -> handleSavePassword());

        fieldContainer.getChildren().addAll(passwordField, confirmPasswordField, saveBtn);
    }

//methods to update stuff
    private void handleSaveUsername() {
        User currentUser = SessionManager.getCurrentUser();
        if (currentUser == null) {
            AlertHelper.showWarning("Error", "No user is logged in.");
            return;
        }

        String newUsername = usernameField.getText().trim();
        if (newUsername.isEmpty()) {
            AlertHelper.showWarning("Empty Field", "Please enter a username.");
            return;
        }

        currentUser.setUsername(newUsername);

        saveUser(currentUser);
    }

    private void handleSaveEmail() {
        User currentUser = SessionManager.getCurrentUser();
        if (currentUser == null) {
            AlertHelper.showWarning("Error", "No user is logged in.");
            return;
        }

        String newEmail = emailField.getText().trim();
        if (newEmail.isEmpty()) {
            AlertHelper.showWarning("Empty Field", "Please enter an email.");
            return;
        }

        currentUser.setEmail(newEmail);
        saveUser(currentUser);
    }

    private void handleSavePassword() {
        User currentUser = SessionManager.getCurrentUser();
        if (currentUser == null) {
            AlertHelper.showWarning("Error", "No user is logged in.");
            return;
        }

        String newPassword = passwordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();

        if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
            AlertHelper.showWarning("Empty Field", "Please fill both password fields.");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            AlertHelper.showWarning("Mismatch", "Passwords do not match.");
            return;
        }

        currentUser.setPassword(newPassword);
        saveUser(currentUser);

        passwordField.clear();
        confirmPasswordField.clear();
    }

    private void saveUser(User user) {
        UserTable userTable = new UserTable();

        if (controlCenter != null) {
            controlCenter.refreshUsername();
        }

        if (userTable.updateUser(user)) {
            SessionManager.login(user); // refresh session
            AlertHelper.showInfo("SUCCESS", "User information updated!");
            fieldContainer.getChildren().clear();
        } else {
            AlertHelper.showWarning("FAILURE", "User information could not be updated! user already exists.");
        }
    }
}
