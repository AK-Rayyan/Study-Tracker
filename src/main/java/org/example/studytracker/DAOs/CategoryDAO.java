package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Category;
/**
 * Data Access Object interface for performing CRUD operations on {@link Category} entities.
 * <p>
 * Implementations of this interface should handle all database interactions
 * related to categories, such as inserting, retrieving by name, or retrieving by ID.
 */
public interface CategoryDAO {

    /**
     * Inserts a new {@link Category} into the data source.
     *
     * @param category the category to add; must not be {@code null}
     */
    public void addCategory(Category category);
    /**
     * Retrieves a {@link Category} by its name.
     *
     * @param catName the name of the category to retrieve; must not be {@code null}
     * @return the matching {@link Category}, or {@code null} if no category exists with that name
     */
    public Category getCategory(String catName);
    /**
     * Retrieves a {@link Category} by its unique ID.
     *
     * @param catId the ID of the category to retrieve
     * @return the matching {@link Category}, or {@code null} if no category exists with that ID
     */
    public Category getCategory(int catId);

}
