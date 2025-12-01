package org.example.studytracker.Tables;

import org.example.studytracker.DAOs.CourseDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.POJO.Category;
import org.example.studytracker.POJO.Course;
import org.example.studytracker.POJO.Instructor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static org.example.studytracker.Database.DBConst.*;

public class CourseTable implements CourseDAO {
    Database db = Database.getInstance();

    @Override
    public void addCourse(Course course) {
        String query = "INSERT INTO " + TABLE_COURSE +
                "(" + COURSE_COLUMN_CODE + ", " + COURSE_COLUMN_NAME  + ", " +  COURSE_COLUMN_INSTRUCTOR_ID + ") VALUES ('" +
                course.getCourseCode() + "', '" + course.getCourseName() + "', " + course.getInstructorId() +  ")";

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Course Created");
        } catch (SQLException e) {
            AlertHelper.showWarning("ERROR","Could not add course! try again.");
        }

    }

    @Override
    public Course getCourse(String courseCode, int instructorId) {

        String query = "SELECT * FROM " + TABLE_COURSE +
                " WHERE " + COURSE_COLUMN_CODE + " = '" + courseCode + "' AND " + COURSE_COLUMN_INSTRUCTOR_ID + " = " + instructorId;

        try {
            Statement getCourse = db.getConnection().createStatement();
            ResultSet resultSet = getCourse.executeQuery(query);
            if (resultSet.next()) {
                Course course = new Course(
                        resultSet.getInt(COURSE_COLUMN_ID),
                        resultSet.getString(COURSE_COLUMN_CODE),
                        resultSet.getString(COURSE_COLUMN_NAME),
                        resultSet.getInt(COURSE_COLUMN_INSTRUCTOR_ID)
                );
                return course;
            }
        } catch (Exception e ) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Course getCourse(int courseId) {
        String query = "SELECT * FROM " + TABLE_COURSE +
                " WHERE " + COURSE_COLUMN_ID + " = " + courseId;

        try {
            Statement getCourse = db.getConnection().createStatement();
            ResultSet resultSet = getCourse.executeQuery(query);
            if (resultSet.next()) {
                Course course = new Course(
                        resultSet.getInt(COURSE_COLUMN_ID),
                        resultSet.getString(COURSE_COLUMN_CODE),
                        resultSet.getString(COURSE_COLUMN_NAME),
                        resultSet.getInt(COURSE_COLUMN_INSTRUCTOR_ID)
                );
                return course;
            }
        } catch (Exception e ) {
            e.printStackTrace();
        }
        return null;
    }


}
