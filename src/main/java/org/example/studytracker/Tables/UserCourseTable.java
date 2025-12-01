package org.example.studytracker.Tables;

import org.example.studytracker.DAOs.UserCourseDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.POJO.Course;
import org.example.studytracker.POJO.User;
import org.example.studytracker.POJO.UserCourse;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import static org.example.studytracker.Database.DBConst.*;

public class UserCourseTable implements UserCourseDAO {

    Database db = Database.getInstance();

    @Override
    public ArrayList<Course> getAllUserCourses(User user) {
        if (user == null) {
            return new ArrayList<>();
        } else {
            String query = "SELECT " +
                    "c." + COURSE_COLUMN_ID + ", " +
                    "c." + COURSE_COLUMN_CODE + ", " +
                    "c." + COURSE_COLUMN_NAME + ", " +
                    "c." + COURSE_COLUMN_INSTRUCTOR_ID +
                    " FROM " + TABLE_COURSE + " c " +
                    " JOIN " + TABLE_USER_COURSE + " uc ON c." + COURSE_COLUMN_ID + " = uc." + USER_COURSE_COLUMN_COURSE_ID +
                    " WHERE uc." + USER_COURSE_COLUMN_USER_ID + " = " + user.getId() +
                    " ORDER BY c." + COURSE_COLUMN_NAME + " ASC;";

            ArrayList<Course> userCourses = new ArrayList<>();

            try {
                Statement getCourses = db.getConnection().createStatement();
                ResultSet resultSet = getCourses.executeQuery(query);

                while (resultSet.next()) {
                    userCourses.add(new Course(
                            resultSet.getInt(COURSE_COLUMN_ID),
                            resultSet.getString(COURSE_COLUMN_CODE),
                            resultSet.getString(COURSE_COLUMN_NAME),
                            resultSet.getInt(COURSE_COLUMN_INSTRUCTOR_ID)
                    ));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return userCourses;
        }
    }

    @Override
    public void addUserCourse(UserCourse userCourse) {
        String query = "INSERT INTO " + TABLE_USER_COURSE +
                "(" + USER_COURSE_COLUMN_USER_ID + "," + USER_COURSE_COLUMN_COURSE_ID + ") VALUES (" +
                userCourse.getUserId() + "," + userCourse.getCourseId() + ");";

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Course Assigned");
        } catch (SQLException e) {
            AlertHelper.showWarning("DUPLICATE Course","Course already assigned...");
        }
    }

    @Override
    public void deleteUserCourses(int userId, int courseId) {

        String query = "DELETE FROM " + TABLE_USER_COURSE +
                " WHERE " + USER_COURSE_COLUMN_USER_ID + "= " + userId +
                " AND " + USER_COURSE_COLUMN_COURSE_ID + "= " + courseId;

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Course Unassigned");
        } catch (SQLException e) {
            AlertHelper.showWarning("Something went wrong","Unable to delete usercourse...");
        }

    }
}
