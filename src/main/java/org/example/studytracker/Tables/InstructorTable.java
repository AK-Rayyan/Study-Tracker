package org.example.studytracker.Tables;

import org.example.studytracker.DAOs.InstructorDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.POJO.Instructor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static org.example.studytracker.Database.DBConst.*;

public class InstructorTable implements InstructorDAO {
    Database db = Database.getInstance();

    @Override
    public void addInstructor(Instructor instructor) {
        String query = "INSERT INTO " + TABLE_INSTRUCTOR +
                "(" + INSTRUCTOR_COLUMN_NAME  + ") VALUES ('" +
                instructor.getName() + "')";

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Instructor Created");
        } catch (SQLException e) {
            AlertHelper.showWarning("ERROR","Could not add instructor! try again.");
        }
    }

    @Override
    public Instructor getInstructor(String name) {
        String query = "SELECT * FROM " + TABLE_INSTRUCTOR + " WHERE " + INSTRUCTOR_COLUMN_NAME + " = '" + name + "'";

        try {
            Statement getInstructor = db.getConnection().createStatement();
            ResultSet resultSet = getInstructor.executeQuery(query);
            if (resultSet.next()) {
                Instructor instructor = new Instructor(
                        resultSet.getInt(INSTRUCTOR_COLUMN_ID),
                        resultSet.getString(INSTRUCTOR_COLUMN_NAME)
                );
                return instructor;
            }
        } catch (Exception e ) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Instructor getInstructor(int id) {
        String query = "SELECT * FROM " + TABLE_INSTRUCTOR + " WHERE " + INSTRUCTOR_COLUMN_ID + " = '" + id + "'";

        try {
            Statement getInstructor = db.getConnection().createStatement();
            ResultSet resultSet = getInstructor.executeQuery(query);
            if (resultSet.next()) {
                Instructor instructor = new Instructor(
                        resultSet.getInt(INSTRUCTOR_COLUMN_ID),
                        resultSet.getString(INSTRUCTOR_COLUMN_NAME)
                );
                return instructor;
            }
        } catch (Exception e ) {
            e.printStackTrace();
        }
        return null;
    }

}