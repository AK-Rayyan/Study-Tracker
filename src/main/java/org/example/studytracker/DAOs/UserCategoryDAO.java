package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Category;
import org.example.studytracker.POJO.User;
import org.example.studytracker.POJO.UserCategory;

import java.util.ArrayList;

public interface UserCategoryDAO {
    public ArrayList<Category> getAllUserCategories(User user);
    public void addUserCategory(UserCategory userCategory);
    public void deleteUserCategory(UserCategory userCategory);
}
