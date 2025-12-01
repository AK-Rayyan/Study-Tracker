package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.*;

import java.util.ArrayList;

public interface UserCourseDAO {
    public ArrayList<Course> getAllUserCourses(User user);
    public void addUserCourse(UserCourse userCourse);
    public void deleteUserCourses(int userId, int courseId);
}
