package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Instructor;
import org.example.studytracker.POJO.User;
import org.example.studytracker.POJO.UserCategory;
import org.example.studytracker.POJO.UserInstructor;

import java.util.ArrayList;

public interface UserInstructorDAO {
    public ArrayList<Instructor> getAllUserInstructors(User user);
    public void addUserInstructor(UserInstructor userInstructor);
    public void deleteUserInstructor(UserInstructor userInstructor);
}
