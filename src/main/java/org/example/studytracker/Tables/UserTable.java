package org.example.studytracker.Tables;

import org.example.studytracker.DAOs.UserDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.POJO.User;

import java.sql.ResultSet;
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
    public User getUser(int id) {
        String query = "SELECT * FROM " + TABLE_USER + " WHERE " + USER_COLUMN_ID + " = " + id;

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
        } catch (Exception e ) {
            e.printStackTrace();
        }

        return null;
    }
}
