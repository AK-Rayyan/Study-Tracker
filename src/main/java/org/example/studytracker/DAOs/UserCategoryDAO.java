package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Category;
import org.example.studytracker.POJO.User;
import org.example.studytracker.POJO.UserCategory;

import java.util.ArrayList;

/**
 * Data Access Object interface for managing the relationship between {@link User}
 * and {@link Category} entities.
 * <p>
 * Implementations of this interface should handle retrieval of categories
 * associated with a user, as well as adding or removing user–category mappings.
 */
public interface UserCategoryDAO {

    /**
     * Retrieves all {@link Category} entries associated with a given {@link User}.
     *
     * @param user the user whose categories are being retrieved; must not be {@code null}
     * @return an {@link ArrayList} of categories linked to the user; never {@code null}
     */
    ArrayList<Category> getAllUserCategories(User user);

    /**
     * Creates a new association between a {@link User} and a {@link Category}.
     *
     * @param userCategory the user–category mapping to add; must not be {@code null}
     */
    void addUserCategory(UserCategory userCategory);

    /**
     * Removes the association between a user and a category.
     *
     * @param userId the ID of the user
     * @param catId  the ID of the category
     */
    void deleteUserCategory(int userId, int catId);
}
