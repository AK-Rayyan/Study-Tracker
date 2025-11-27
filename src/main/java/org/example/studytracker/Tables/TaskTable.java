package org.example.studytracker.Tables;

import org.example.studytracker.DAOs.TaskDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.POJO.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import static org.example.studytracker.Database.DBConst.*;

public class TaskTable implements TaskDAO {
    Database db = Database.getInstance();


    @Override
    public ArrayList<Task> getAllTasks(User user) {
        String query =     "SELECT * FROM " + TABLE_TASK + " " +
                "WHERE " + TASK_COLUMN_USER_ID + " = " + user.getId() + " " +
                "ORDER BY " + TASK_COLUMN_DUE_DATE + " ASC;";

        ArrayList<Task> tasks = new ArrayList<>();

        try {
            Statement getTasks = db.getConnection().createStatement();
            ResultSet resultSet = getTasks.executeQuery(query);

            while (resultSet.next()) {
                tasks.add(new Task(
                        resultSet.getInt(TASK_COLUMN_ID),
                        resultSet.getInt(TASK_COLUMN_USER_ID),
                        resultSet.getInt(TASK_COLUMN_CATEGORY_ID),
                        resultSet.getString(TASK_COLUMN_COURSE_ID),
                        resultSet.getString(TASK_COLUMN_NAME),
                        resultSet.getDate(TASK_COLUMN_DUE_DATE),
                        resultSet.getInt(TASK_COLUMN_PRIORITY_ID),
                        resultSet.getBoolean(TASK_COLUMN_STATUS),
                        resultSet.getInt(TASK_COLUMN_WEIGHT)
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return tasks;
    }

    @Override
    public void addTask(Task task) {
        String query = "REPLACE INTO " + TABLE_TASK +
                "(" +  TASK_COLUMN_USER_ID +  ", " + TASK_COLUMN_NAME + ", " + TASK_COLUMN_CATEGORY_ID + ", " + TASK_COLUMN_COURSE_ID + ", " + TASK_COLUMN_DUE_DATE + ", " + TASK_COLUMN_PRIORITY_ID + ", " + TASK_COLUMN_STATUS + ", " + TASK_COLUMN_WEIGHT + ") VALUES (" +
                task.getUserID() + ", '" + task.getTaskName() + "', " + task.getCategoryID() + ", '" + task.getCourseID() + "', '" + task.getDueDate() + "', " + task.getPriorityId() + ", '" + (task.isStatus() ? "COMPLETE" : "INCOMPLETE") + "', " + task.getWeight() + ")";

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Task Created");
        } catch (SQLException e) {
            AlertHelper.showWarning("ERROR","Could not add task! try again.");
        }
    }

    @Override
    public void deleteTask(Task task) {

        String query = "DELETE FROM " + TABLE_TASK +
                " WHERE " + TASK_COLUMN_ID + " = " + task.getTaskID();

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Task - " + task.getTaskName() + " deleted successfully.");
        } catch (SQLException e) {
            System.err.println("Error deleting task ID " + task.getTaskID() + ": " + e.getMessage());
        }
    }
}
