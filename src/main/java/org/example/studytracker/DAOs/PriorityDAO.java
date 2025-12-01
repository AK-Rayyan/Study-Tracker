package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Category;
import org.example.studytracker.POJO.Priority;

import java.util.ArrayList;

public interface PriorityDAO {
    ArrayList<Priority> getAllPriorities();
    public Priority getPriority(int priorityId);
}
