package org.example.studytracker.Tables;

import org.example.studytracker.DAOs.UserInstructorDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.POJO.Instructor;
import org.example.studytracker.POJO.User;
import org.example.studytracker.POJO.UserInstructor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import static org.example.studytracker.Database.DBConst.*;

public class UserInstructorTable implements UserInstructorDAO {
    Database db = Database.getInstance();

    @Override
    public ArrayList<Instructor> getAllUserInstructors(User user) {
        if (user == null) {
            return new ArrayList<>();
        } else {
            String query = "SELECT " +
                    "c." + INSTRUCTOR_COLUMN_ID + ", " +
                    "c." + INSTRUCTOR_COLUMN_NAME +
                    " FROM " + TABLE_INSTRUCTOR + " c " +
                    " JOIN " + TABLE_USER_INSTRUCTOR + " uc ON c." + INSTRUCTOR_COLUMN_ID + " = uc." + USER_INSTRUCTOR_COLUMN_INSTRUCTOR_ID +
                    " WHERE uc." + USER_INSTRUCTOR_COLUMN_USER_ID + " = " + user.getId() +
                    " ORDER BY c." + INSTRUCTOR_COLUMN_NAME + " ASC;";

            ArrayList<Instructor> userInstructor = new ArrayList<>();

            try {
                Statement getInstructors = db.getConnection().createStatement();
                ResultSet resultSet = getInstructors.executeQuery(query);

                while (resultSet.next()) {
                    userInstructor.add(new Instructor(
                            resultSet.getInt(INSTRUCTOR_COLUMN_ID),
                            resultSet.getString(INSTRUCTOR_COLUMN_NAME)
                    ));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return userInstructor;
        }
    }

    @Override
    public void addUserInstructor(UserInstructor userInstructor) {

        String query = "INSERT INTO " + TABLE_USER_INSTRUCTOR +
                "(" + USER_INSTRUCTOR_COLUMN_USER_ID + "," + USER_INSTRUCTOR_COLUMN_INSTRUCTOR_ID + ") VALUES (" +
                userInstructor.getUserId() + "," + userInstructor.getInstructorId() + ");";


        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Instructor Assigned");
        } catch (SQLException e) {
            AlertHelper.showWarning("DUPLICATE Instructor","Instructor already assigned...");
        }
    }

    @Override
    public void deleteUserInstructor(int userId, int instructorId) {

        String query = "DELETE FROM " + TABLE_USER_INSTRUCTOR +
                " WHERE " + USER_INSTRUCTOR_COLUMN_USER_ID + "= " + userId +
                " AND " + USER_INSTRUCTOR_COLUMN_INSTRUCTOR_ID + "= " + instructorId;

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Instructor Unassigned");
        } catch (SQLException e) {
            AlertHelper.showWarning("Something went wrong","Unable to delete userinstructor...");
        }

    }
}
