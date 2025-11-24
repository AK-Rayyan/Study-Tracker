package org.example.studytracker.Tables;

import org.example.studytracker.DAOs.UserCategoryDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.POJO.Category;
import org.example.studytracker.POJO.User;
import org.example.studytracker.POJO.UserCategory;
import org.example.studytracker.Panes.TasksPane;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import static org.example.studytracker.Database.DBConst.*;
import static org.example.studytracker.Database.DBConst.USER_COLUMN_PASSWORD;

public class UserCategoryTable implements UserCategoryDAO {

    Database db = Database.getInstance();
    ArrayList<UserCategory> userCategories;

    @Override
    public ArrayList<Category> getAllUserCategories(User user) {

        if (user == null) {
            return new ArrayList<>();
        } else {
            String query = "SELECT " +
                    "c." + CATEGORY_COLUMN_ID + ", " +
                    "c." + CATEGORY_COLUMN_NAME +
                    " FROM " + TABLE_CATEGORY + " c " +
                    " JOIN " + TABLE_USER_CATEGORY + " uc ON c." + CATEGORY_COLUMN_ID + " = uc." + USER_CATEGORY_COLUMN_CATEGORY_ID +
                    " WHERE uc." + USER_CATEGORY_COLUMN_USER_ID + " = " + user.getId() +
                    " ORDER BY c." + CATEGORY_COLUMN_NAME + " ASC;";

            ArrayList<Category> userCategories = new ArrayList<>();

            try {
                Statement getCategories = db.getConnection().createStatement();
                ResultSet resultSet = getCategories.executeQuery(query);

                while (resultSet.next()) {
                    userCategories.add(new Category(
                            resultSet.getInt(CATEGORY_COLUMN_ID),
                            resultSet.getString(CATEGORY_COLUMN_NAME)
                    ));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return userCategories;
        }
    }

    @Override
    public UserCategory getUserCategory(int userId) {
        return null;
    }

    @Override
    public void addCategory(UserCategory userCategory) {
        String query = "INSERT INTO " + TABLE_USER_CATEGORY +
                "(" + USER_CATEGORY_COLUMN_USER_ID + "," + USER_CATEGORY_COLUMN_CATEGORY_ID + ") VALUES ('" +
                userCategory.getUserId() + "','" + userCategory.getCatId() + "');";

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Category Created");
        } catch (SQLException e) {
//            AlertHelper.showWarning("DUPLICATE Category","Category already exists...");
        }
    }
}
