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
                    USER_COLUMN_USERNAME + " varchar(50) UNIQUE," +
                    USER_COLUMN_EMAIL + " varchar(100) UNIQUE," +
                    USER_COLUMN_PASSWORD + " varchar(255)," +
                    "PRIMARY KEY (" + USER_COLUMN_ID + ")" +
                    ");";



    //CATEGORY TABLE
    public static final String TABLE_CATEGORY = "category";
    public static final String CATEGORY_COLUMN_ID = "catId";
    public static final String CATEGORY_COLUMN_NAME = "catName";

    public static final String CREATE_TABLE_CATEGORY =
            "CREATE TABLE " + TABLE_CATEGORY + " (" +
                    CATEGORY_COLUMN_ID + " int NOT NULL AUTO_INCREMENT," +
                    CATEGORY_COLUMN_NAME + " varchar(100) UNIQUE," +
                    "PRIMARY KEY (" + CATEGORY_COLUMN_ID + ")" +
                    ");";

    public static final String INSERT_INFO_CATEGORY =
            "INSERT INTO " + TABLE_CATEGORY + " (" + CATEGORY_COLUMN_NAME + ") VALUES " +
                    "('Quiz'), " +
                    "('Assignment'), " +
                    "('Test'), " +
                    "('Lab'), " +
                    "('Project'), " +
                    "('Portfolio'), " +
                    "('Presentation');";

    // USER CATEGORY TABLE
    public static final String TABLE_USER_CATEGORY = "userCategory";
    public static final String USER_CATEGORY_COLUMN_USER_ID = "userId";
    public static final String USER_CATEGORY_COLUMN_CATEGORY_ID = "catId";

    public static final String CREATE_TABLE_USER_CATEGORY =
            "CREATE TABLE " + TABLE_USER_CATEGORY + " (" +
                    USER_CATEGORY_COLUMN_USER_ID + " int NOT NULL," +
                    USER_CATEGORY_COLUMN_CATEGORY_ID + " int NOT NULL," +
                    "PRIMARY KEY (" + USER_CATEGORY_COLUMN_USER_ID + ", " + USER_CATEGORY_COLUMN_CATEGORY_ID + ")," +
                    "FOREIGN KEY (" + USER_CATEGORY_COLUMN_USER_ID + ")" +
                        "REFERENCES " + TABLE_USER + "(" + USER_COLUMN_ID + ")," +
                    "FOREIGN KEY (" + USER_CATEGORY_COLUMN_CATEGORY_ID + ")" +
                        "REFERENCES " + TABLE_CATEGORY + "(" + CATEGORY_COLUMN_ID + ")" +
                    ");";
}