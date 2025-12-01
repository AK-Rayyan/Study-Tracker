package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.User;

import java.util.ArrayList;

public interface UserDAO {
    public ArrayList<User> getAllUsers();
    public User getUser(String username);
    public void addUser(User user);
    public void updateUser(User user);
    public void deleteUser();
}
