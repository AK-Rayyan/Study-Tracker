package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Instructor;
import org.example.studytracker.POJO.User;
import org.example.studytracker.POJO.UserCategory;
import org.example.studytracker.POJO.UserInstructor;

import java.util.ArrayList;

/**
 * Data Access Object interface for managing the relationship between {@link User}
 * and {@link Instructor} entities.
 * <p>
 * Implementations of this interface should provide functionality to retrieve,
 * create, and remove user–instructor associations.
 */
public interface UserInstructorDAO {

    /**
     * Retrieves all {@link Instructor} entries associated with a given {@link User}.
     *
     * @param user the user whose instructors are to be retrieved; must not be {@code null}
     * @return an {@link ArrayList} of instructors linked to the user; never {@code null}
     */
    ArrayList<Instructor> getAllUserInstructors(User user);

    /**
     * Creates a new association between a {@link User} and an {@link Instructor}.
     *
     * @param userInstructor the user–instructor mapping to add; must not be {@code null}
     */
    void addUserInstructor(UserInstructor userInstructor);

    /**
     * Removes the association between a user and an instructor.
     *
     * @param userId       the ID of the user
     * @param instructorId the ID of the instructor
     */
    void deleteUserInstructor(int userId, int instructorId);
}
