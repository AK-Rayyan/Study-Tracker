package org.example.studytracker.Tables;

import org.example.studytracker.DAOs.CategoryDAO;
import org.example.studytracker.Database.Database;
import org.example.studytracker.Helpers.AlertHelper;
import org.example.studytracker.POJO.Category;
import org.example.studytracker.POJO.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static org.example.studytracker.Database.DBConst.*;

public class CategoryTable implements CategoryDAO {

    Database db = Database.getInstance();

    @Override
    public void addCategory(Category category) {
        String query = "INSERT INTO " + TABLE_CATEGORY +
                "(" + CATEGORY_COLUMN_NAME + ") VALUES ('" +
                category.getCatName() + "');";

        try {
            db.getConnection().createStatement().execute(query);
            System.out.println("Category Created");
        } catch (SQLException e) {
            AlertHelper.showWarning("DUPLICATE Category","Category already exists...");
        }
    }

    @Override
    public Category getCategory(String catName) {
        String query = "SELECT * FROM " + TABLE_CATEGORY + " WHERE " + CATEGORY_COLUMN_NAME + " = '" + catName + "'";

        try {
            Statement getCategory = db.getConnection().createStatement();
            ResultSet resultSet = getCategory.executeQuery(query);
            if (resultSet.next()) {
                Category cat = new Category(
                        resultSet.getInt(CATEGORY_COLUMN_ID),
                        resultSet.getString(CATEGORY_COLUMN_NAME)
                );
                return cat;
            }
        } catch (Exception e ) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Category getCategory(int catId) {
        String query = "SELECT * FROM " + TABLE_CATEGORY + " WHERE " + CATEGORY_COLUMN_ID + " = '" + catId + "'";

        try {
            Statement getCategory = db.getConnection().createStatement();
            ResultSet resultSet = getCategory.executeQuery(query);
            if (resultSet.next()) {
                Category cat = new Category(
                        resultSet.getInt(CATEGORY_COLUMN_ID),
                        resultSet.getString(CATEGORY_COLUMN_NAME)
                );
                return cat;
            }
        } catch (Exception e ) {
            e.printStackTrace();
        }
        return null;
    }
}
