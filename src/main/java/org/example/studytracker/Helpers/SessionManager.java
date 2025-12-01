package org.example.studytracker.Helpers;

import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Panes.Login;
import org.example.studytracker.Panes.TasksPane;

/**
 * Manages the currently logged-in user.
 */
public class SessionManager {
    private static User currentUser;

    // Set the logged-in user
    public static void login(User user) {
        currentUser = user;
    }

    // Get the logged-in user
    public static User getCurrentUser() {
        return currentUser;
    }

    //clear session

    public static void logout() {
        currentUser = null;
        if (!SessionManager.isLoggedIn()) {
            HelloApplication.mainStage.setScene(new Scene(new Login(),1024, 768));
        }
    }

    // Check if someone is logged in
    public static boolean isLoggedIn() {
        return currentUser != null;
    }
}
