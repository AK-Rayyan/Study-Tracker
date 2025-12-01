package org.example.studytracker.POJO;

public class Priority {
    private int priorityId;
    private String priorityLevel;


    public Priority(int priorityId, String priorityLevel) {
        this.priorityId = priorityId;
        this.priorityLevel = priorityLevel;
    }

    public Priority(String priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public int getPriorityId() {
        return priorityId;
    }
    public void setPriorityId(int priorityId) {
        this.priorityId = priorityId;
    }

    public String getPriorityLevel() {
        return priorityLevel;
    }
    public void setPriorityLevel(String priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    @Override
    public String toString() {
        return priorityLevel;
    }
}
