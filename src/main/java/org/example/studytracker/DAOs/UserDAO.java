package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.User;

import java.util.ArrayList;

public interface UserDAO {
    public ArrayList<User> getAllUsers();
    public User getUser(int id);
}
