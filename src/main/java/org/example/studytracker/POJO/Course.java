package org.example.studytracker.POJO;

public class Course {

    private int courseId;
    private String courseName;
    private int instructorId;

    public Course(int courseId, String courseName, int instructorId) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructorId = instructorId;
    }

    public Course(String courseName, int instructorId) {
        this.courseName = courseName;
        this.instructorId = instructorId;
    }



    public int getCourseId() {
        return courseId;
    }
    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getInstructorId() {
        return instructorId;
    }
    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
    }
}
