package org.example.studytracker.Tables;

import org.example.studytracker.DAOs.TaskDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.POJO.Category;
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

                int evaluationInt = resultSet.getInt(TASK_COLUMN_EVALUATION);
                Integer evaluation = null;

                if (!resultSet.wasNull()) {
                    evaluation = evaluationInt;
                }

                tasks.add(new Task(
                        resultSet.getInt(TASK_COLUMN_ID),
                        resultSet.getInt(TASK_COLUMN_USER_ID),
                        resultSet.getInt(TASK_COLUMN_CATEGORY_ID),
                        resultSet.getInt(TASK_COLUMN_COURSE_ID),
                        resultSet.getString(TASK_COLUMN_NAME),
                        resultSet.getDate(TASK_COLUMN_DUE_DATE).toLocalDate(),
                        resultSet.getInt(TASK_COLUMN_PRIORITY_ID),
                        resultSet.getString(TASK_COLUMN_STATUS),
                        resultSet.getInt(TASK_COLUMN_WEIGHT),
                        evaluation
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return tasks;
    }

    @Override
    public Task getTask(int taskId) {
        String query = "SELECT * FROM " + TABLE_TASK + " WHERE " + TASK_COLUMN_ID + " = '" + taskId + "'";

        try {
            Statement getTask = db.getConnection().createStatement();
            ResultSet resultSet = getTask.executeQuery(query);
            if (resultSet.next()) {
                Task task = new Task(
                        resultSet.getInt(TASK_COLUMN_ID),
                        resultSet.getInt(TASK_COLUMN_USER_ID),
                        resultSet.getInt(TASK_COLUMN_CATEGORY_ID),
                        resultSet.getInt(TASK_COLUMN_COURSE_ID),
                        resultSet.getString(TASK_COLUMN_NAME),
                        resultSet.getDate(TASK_COLUMN_DUE_DATE).toLocalDate(),
                        resultSet.getInt(TASK_COLUMN_PRIORITY_ID),
                        resultSet.getString(TASK_COLUMN_STATUS),
                        resultSet.getInt(TASK_COLUMN_WEIGHT),
                        resultSet.getInt(TASK_COLUMN_EVALUATION)
                );
                return task;
            }
        } catch (Exception e ) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void addTask(Task task) {
        String query = "INSERT INTO " + TABLE_TASK +
                "(" +  TASK_COLUMN_USER_ID +  ", " + TASK_COLUMN_NAME + ", " + TASK_COLUMN_CATEGORY_ID + ", " + TASK_COLUMN_COURSE_ID + ", " + TASK_COLUMN_DUE_DATE + ", " + TASK_COLUMN_PRIORITY_ID  + ", " + TASK_COLUMN_WEIGHT + ") VALUES (" +
                task.getUserID() + ", '" + task.getTaskName() + "', " + task.getCategoryID() + ", " + task.getCourseID() + ", '" + task.getDueDate() + "', " + task.getPriorityId()  + ", " + task.getWeight() + ")";

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Task Created");
        } catch (SQLException e) {
            AlertHelper.showWarning("ERROR","Could not add task! try again.");
        }
    }

    @Override
    public void updateTask(Task task) {

        String evaluation;
        if (task.getEvaluation() == null) {
            evaluation = "NULL";
        } else {
            evaluation = String.valueOf(task.getEvaluation());
        }

        String query = "UPDATE " + TABLE_TASK + " SET " +
                TASK_COLUMN_NAME + " = '" + task.getTaskName() + "', " +
                TASK_COLUMN_CATEGORY_ID + " = " + task.getCategoryID() + ", " +
                TASK_COLUMN_COURSE_ID + " = " + task.getCourseID() + ", " +
                TASK_COLUMN_DUE_DATE + " = '" + task.getDueDate() + "', " +
                TASK_COLUMN_PRIORITY_ID + " = " + task.getPriorityId() + ", " +
                TASK_COLUMN_STATUS + " = '" + task.getStatus() + "', " +
                TASK_COLUMN_WEIGHT + " = " + task.getWeight() + ", " +
                TASK_COLUMN_EVALUATION + " = " + evaluation + " " +
                "WHERE " + TASK_COLUMN_ID + " = " + task.getTaskID();

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Task Updated");
        } catch (SQLException e) {
            AlertHelper.showWarning("ERROR", "Could not update task! try again.");
        }
    }

    @Override
    public void deleteTask(int taskId) {

        String query = "DELETE FROM " + TABLE_TASK +
                " WHERE " + TASK_COLUMN_ID + " = " + taskId;

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Task - " + taskId + " deleted successfully.");
        } catch (SQLException e) {
            System.err.println("Error deleting task ID " + taskId + ": " + e.getMessage());
        }
    }
}
