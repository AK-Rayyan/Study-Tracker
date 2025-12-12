package org.example.studytracker.Tables;

import org.example.studytracker.DAOs.UserDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.HelloApplication;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.Helpers.SessionManager;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Panes.HomePane;
import org.example.studytracker.Scenes.HomeScene;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import static org.example.studytracker.Database.DBConst.*;

public class UserTable implements UserDAO {

    Database db = Database.getInstance();
    ArrayList<User> users;

    @Override
    public ArrayList<User> getAllUsers() {
        String query = "SELECT * FROM " + TABLE_USER;
        users = new ArrayList<>();

        try {
            Statement getUsers = db.getConnection().createStatement();
            ResultSet resultSet = getUsers.executeQuery(query);

            while (resultSet.next()) {
                users.add(new User(
                        resultSet.getInt(USER_COLUMN_ID),
                        resultSet.getString(USER_COLUMN_USERNAME),
                        resultSet.getString(USER_COLUMN_EMAIL),
                        resultSet.getString(USER_COLUMN_PASSWORD)
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }

    @Override
    public User getUser(String username) {
        String query = "SELECT * FROM " + TABLE_USER + " WHERE " + USER_COLUMN_USERNAME + " = '" + username + "'";

        try {
            Statement getUser = db.getConnection().createStatement();
            ResultSet resultSet = getUser.executeQuery(query);
            if (resultSet.next()) {
                User user = new User(
                        resultSet.getInt(USER_COLUMN_ID),
                        resultSet.getString(USER_COLUMN_USERNAME),
                        resultSet.getString(USER_COLUMN_EMAIL),
                        resultSet.getString(USER_COLUMN_PASSWORD)
                );
                return user;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean addUser(User user) {
        boolean success = false;
        String query = "INSERT INTO " + TABLE_USER +
                "(" + USER_COLUMN_USERNAME + "," +
                USER_COLUMN_EMAIL + "," +
                USER_COLUMN_PASSWORD + ") VALUES ('" +
                user.getUsername() + "','" + user.getEmail() + "','" + user.getPassword() + "')";

        try {
            db.getConnection().createStatement().execute(query);
            success = true;
            System.out.println("User Created");
        } catch (SQLException e) {
            System.out.println("User COULD NOT BE SIGNED UP");
            AlertHelper.showWarning("DUPLICATE ACCOUNT", "Account already exists... Please sign in");
        }

        if (success) {
            UserTable userInfo = new UserTable();
            SessionManager.login(userInfo.getUser(user.getUsername()));
            HelloApplication.mainStage.setScene(new HomeScene());
            HomePane.refreshList();
            HelloApplication.mainStage.getScene().getStylesheets().add("styles.css");
            return success;
        }else
            return success;
    }

    @Override
    public void deleteUser() {
    }

    public boolean updateUser(User user) {
        String query = "UPDATE " + TABLE_USER + " SET " +
                USER_COLUMN_USERNAME + " = '" + user.getUsername() + "', " +
                USER_COLUMN_EMAIL + " = '" + user.getEmail() + "', " +
                USER_COLUMN_PASSWORD + " = '" + user.getPassword() + "' " +
                "WHERE " + USER_COLUMN_ID + " = " + user.getId();

        try {
            db.getConnection().createStatement().executeUpdate(query);
            System.out.println("User updated!");
            return true;
        } catch (SQLException e) {
            System.out.println("User could not be updated!");
            return false;
        }

    }
}
