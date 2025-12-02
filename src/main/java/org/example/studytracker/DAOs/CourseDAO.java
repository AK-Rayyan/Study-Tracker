package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Course;
import org.example.studytracker.POJO.Instructor;

/**
 * Data Access Object interface for performing operations on {@link Course} entities.
 * <p>
 * Implementations of this interface are responsible for handling all persistence
 * logic related to courses, including inserting and retrieving course records.
 */
public interface CourseDAO {

    /**
     * Inserts a new {@link Course} into the data source.
     *
     * @param course the course to be added; must not be {@code null}
     */
    void addCourse(Course course);

    /**
     * Retrieves a {@link Course} using its course code and associated instructor ID.
     * <p>
     * Useful for ensuring uniqueness when multiple instructors may teach
     * different sections of the same course code.
     *
     * @param courseCode   the course code identifying the course (e.g., "CIS2500"); must not be {@code null}
     * @param instructorId the unique ID of the instructor teaching the course
     * @return the matching {@link Course}, or {@code null} if no such course exists
     */
    Course getCourse(String courseCode, int instructorId);

    /**
     * Retrieves a {@link Course} by its unique course ID.
     *
     * @param courseId the primary key ID of the course
     * @return the matching {@link Course}, or {@code null} if no course exists with that ID
     */
    Course getCourse(int courseId);
}
