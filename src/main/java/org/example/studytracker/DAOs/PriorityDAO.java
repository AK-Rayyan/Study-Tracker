package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Priority;

import java.util.ArrayList;

/**
 * Data Access Object interface for retrieving {@link Priority} entities.
 * <p>
 * Implementations of this interface should provide access to all priority
 * levels stored in the data source and allow lookup of specific priorities
 * by their unique ID.
 */
public interface PriorityDAO {

    /**
     * Retrieves all available {@link Priority} records from the data source.
     *
     * @return an {@link ArrayList} containing all priorities; never {@code null}
     */
    ArrayList<Priority> getAllPriorities();

    /**
     * Retrieves a single {@link Priority} by its unique ID.
     *
     * @param priorityId the ID of the priority to retrieve
     * @return the matching {@link Priority}, or {@code null} if no priority exists with that ID
     */
    Priority getPriority(int priorityId);
}
