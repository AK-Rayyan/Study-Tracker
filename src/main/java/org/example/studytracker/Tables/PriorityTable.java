package org.example.studytracker.Tables;

import org.example.studytracker.DAOs.PriorityDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.POJO.Category;
import org.example.studytracker.POJO.Priority;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import static org.example.studytracker.Database.DBConst.*;

public class PriorityTable implements PriorityDAO {

    Database db = Database.getInstance();

    @Override
    public ArrayList<Priority> getAllPriorities() {
        String query = "SELECT * FROM " + TABLE_PRIORITY + " ORDER BY " + PRIORITY_COLUMN_NAME + " ASC;";

        ArrayList<Priority> priorities = new ArrayList<>();

        try {
            Statement getPriorities = db.getConnection().createStatement();
            ResultSet resultSet = getPriorities.executeQuery(query);

            while (resultSet.next()) {
                priorities.add(new Priority(
                        resultSet.getInt(PRIORITY_COLUMN_ID),
                        resultSet.getString(PRIORITY_COLUMN_NAME)
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return priorities;
    }

    @Override
    public Priority getPriority(int priorityId) {
        String query = "SELECT * FROM " + TABLE_PRIORITY + " WHERE " + PRIORITY_COLUMN_ID + " = '" + priorityId + "'";

        try {
            Statement getPriority = db.getConnection().createStatement();
            ResultSet resultSet = getPriority.executeQuery(query);
            if (resultSet.next()) {
                Priority priority = new Priority(
                        resultSet.getInt(PRIORITY_COLUMN_ID),
                        resultSet.getString(PRIORITY_COLUMN_NAME)
                );
                return priority;
            }
        } catch (Exception e ) {
            e.printStackTrace();
        }
        return null;
    }
}
