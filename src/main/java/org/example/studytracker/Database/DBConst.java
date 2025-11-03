package org.example.studytracker.Database;

public class DBConst {

    //USER TABLE
    public static final String TABLE_USER = "user";
    public static final String USER_COLUMN_ID = "id";
    public static final String USER_COLUMN_USERNAME = "username";
    public static final String USER_COLUMN_EMAIL = "email";
    public static final String USER_COLUMN_PASSWORD = "password";


    public static final String CREATE_TABLE_USER =
            "CREATE TABLE " + TABLE_USER + " (" +
                    USER_COLUMN_ID + " int NOT NULL AUTO_INCREMENT," +
                    USER_COLUMN_USERNAME + " varchar(50)," + "UNIQUE" +
                    USER_COLUMN_EMAIL + " varchar(100)," + "UNIQUE" +
                    USER_COLUMN_PASSWORD + " varchar(255)," +
                    "PRIMARY KEY (" + USER_COLUMN_ID + ")" +
                    ");";


}