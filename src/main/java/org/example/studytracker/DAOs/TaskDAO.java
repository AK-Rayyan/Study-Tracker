package org.example.studytracker.DAOs;


import org.example.studytracker.POJO.Priority;
import org.example.studytracker.POJO.Task;
import org.example.studytracker.POJO.User;

import java.util.ArrayList;

public interface TaskDAO {

    ArrayList<Task> getAllTasks(User user);
    public void addTask(Task task);
    public void deleteTask(Task task);
}
