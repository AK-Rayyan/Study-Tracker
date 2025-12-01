package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Category;

public interface CategoryDAO {
    public void addCategory(Category category);
    public Category getCategory(String catName);
    public Category getCategory(int catId);

}
