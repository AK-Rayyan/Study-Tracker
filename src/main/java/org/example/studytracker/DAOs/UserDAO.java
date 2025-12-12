package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.User;

import java.util.ArrayList;

/**
 * Data Access Object interface for performing operations on {@link User} entities.
 * <p>
 * Implementations of this interface should manage all persistence logic for users,
 * including retrieval, creation, updating, and deletion.
 */
public interface UserDAO {

    /**
     * Retrieves all {@link User} entries from the data source.
     *
     * @return an {@link ArrayList} containing all users; never {@code null}
     */
    ArrayList<User> getAllUsers();

    /**
     * Retrieves a single {@link User} by username.
     *
     * @param username the username of the user to retrieve; must not be {@code null}
     * @return the matching {@link User}, or {@code null} if no user exists with that username
     */
    User getUser(String username);

    /**
     * Inserts a new {@link User} into the data source.
     *
     * @param user the user to add; must not be {@code null}
     * @return
     */
    boolean addUser(User user);

    /**
     * Updates an existing {@link User} in the data source.
     *
     * @param user the user containing updated fields; must not be {@code null}
     * @return
     */
    boolean updateUser(User user);

    /**
     * Deletes a {@link User} from the data source.
     * <p>
     * Unused as we are not deleting users ever.
     */
    void deleteUser();
}
