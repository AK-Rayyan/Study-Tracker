package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Instructor;

/**
 * Data Access Object interface for performing operations on {@link Instructor} entities.
 * <p>
 * Implementations of this interface should manage all persistence-related
 * behavior for instructors, including creating and retrieving instructor records.
 */
public interface InstructorDAO {

    /**
     * Inserts a new {@link Instructor} into the data source.
     *
     * @param instructor the instructor to add; must not be {@code null}
     */
    void addInstructor(Instructor instructor);

    /**
     * Retrieves an {@link Instructor} by name.
     * <p>
     * If multiple instructors share the same name, implementations may return
     * the first match or define specific behavior.
     *
     * @param name the name of the instructor to retrieve; must not be {@code null}
     * @return the matching {@link Instructor}, or {@code null} if no instructor exists with that name
     */
    Instructor getInstructor(String name);

    Instructor getInstructor(int id);
}
