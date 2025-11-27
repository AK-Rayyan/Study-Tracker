package org.example.studytracker.POJO;

public class UserInstructor {
    private int userId;
    private int instructorId;

    public UserInstructor(int userId, int instructorId) {
        this.userId = userId;
        this.instructorId = instructorId;
    }

    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getInstructorId() {
        return instructorId;
    }
    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
    }
}
