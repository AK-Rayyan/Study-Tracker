package org.example.studytracker.POJO;

public class UserCategory {
    private int userId;
    private int catId;

    public UserCategory(int userId, int catId) {
        this.userId = userId;
        this.catId = catId;
    }

    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getCatId() {
        return catId;
    }
    public void setCatId(int catId) {
        this.catId = catId;
    }
}
