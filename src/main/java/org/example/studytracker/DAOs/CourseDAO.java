package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Course;
import org.example.studytracker.POJO.Instructor;

public interface CourseDAO {
    public void addCourse(Course course);
    public Course getCourse(String courseCode, int instructorId);
    public Course getCourse(int courseId);
}
