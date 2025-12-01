package org.example.studytracker.Helpers;

import org.example.studytracker.POJO.User;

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
    }

    // Check if someone is logged in
    public static boolean isLoggedIn() {
        return currentUser != null;
    }
}
