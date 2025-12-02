package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.*;

import java.util.ArrayList;

/**
 * Data Access Object interface for managing the relationship between {@link User}
 * and {@link Course} entities.
 * <p>
 * Implementations of this interface should provide functionality to retrieve,
 * create, and remove user–course associations.
 */
public interface UserCourseDAO {

    /**
     * Retrieves all {@link Course} entries associated with a given {@link User}.
     *
     * @param user the user whose courses are to be retrieved; must not be {@code null}
     * @return an {@link ArrayList} of courses linked to the user; never {@code null}
     */
    ArrayList<Course> getAllUserCourses(User user);

    /**
     * Creates a new association between a {@link User} and a {@link Course}.
     *
     * @param userCourse the user–course mapping to add; must not be {@code null}
     */
    void addUserCourse(UserCourse userCourse);

    /**
     * Removes the association between a user and a course.
     *
     * @param userId   the ID of the user
     * @param courseId the ID of the course
     */
    void deleteUserCourses(int userId, int courseId);
}
