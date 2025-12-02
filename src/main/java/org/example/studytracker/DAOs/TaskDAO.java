package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Priority;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.POJO.User;

import java.util.ArrayList;

/**
 * Data Access Object interface for performing operations on {@link Task} entities.
 * <p>
 * Implementations of this interface should manage all persistence logic for tasks,
 * including retrieval, creation, updating, and deletion.
 */
public interface TaskDAO {

    /**
     * Retrieves all {@link Task} entries associated with a given {@link User}.
     *
     * @param user the user whose tasks are to be retrieved; must not be {@code null}
     * @return an {@link ArrayList} containing all tasks for the user; never {@code null}
     */
    ArrayList<Task> getAllTasks(User user);

    /**
     * Retrieves a single {@link Task} by its unique ID.
     *
     * @param taskId the ID of the task to retrieve
     * @return the matching {@link Task}, or {@code null} if no task exists with that ID
     */
    Task getTask(int taskId);

    /**
     * Inserts a new {@link Task} into the data source.
     *
     * @param task the task to add; must not be {@code null}
     */
    void addTask(Task task);

    /**
     * Updates an existing {@link Task} in the data source.
     *
     * @param task the task containing updated fields; must not be {@code null}
     */
    void updateTask(Task task);

    /**
     * Deletes a {@link Task} from the data source.
     *
     * @param taskId the ID of the task to delete
     */
    void deleteTask(int taskId);
}
