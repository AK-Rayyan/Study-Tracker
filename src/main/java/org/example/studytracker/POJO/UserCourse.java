package org.example.studytracker.POJO;

public class UserCourse {

    private int userId;
    private int courseId;

    public UserCourse(int userId, int courseId) {
        this.userId = userId;
        this.courseId = courseId;
    }

    public int getCourseId() {
        return courseId;
    }
    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
}
