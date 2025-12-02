package org.example.studytracker.Database;

public class DBConst {

    //USER TABLE
    public static final String TABLE_USER = "user";
    public static final String USER_COLUMN_ID = "id";
    public static final String USER_COLUMN_USERNAME = "username";
    public static final String USER_COLUMN_EMAIL = "email";
    public static final String USER_COLUMN_PASSWORD = "password";
    public static final String USER_COLUMN_THEME = "theme";
    public static final String USER_COLUMN_SOUND = "sound";


    public static final String CREATE_TABLE_USER =
            "CREATE TABLE " + TABLE_USER + " (" +
                    USER_COLUMN_ID + " int NOT NULL AUTO_INCREMENT," +
                    USER_COLUMN_USERNAME + " varchar(50) UNIQUE," +
                    USER_COLUMN_EMAIL + " varchar(100) UNIQUE," +
                    USER_COLUMN_PASSWORD + " varchar(255)," +
//                    USER_COLUMN_THEME + " varchar(255)," +
//                    USER_COLUMN_SOUND + " varchar(255)," +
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



    //INSTRUCTOR TABLE
    public static final String TABLE_INSTRUCTOR = "instructor";
    public static final String INSTRUCTOR_COLUMN_ID = "instructorId";
    public static final String INSTRUCTOR_COLUMN_NAME = "instructorName";

    public static final String CREATE_TABLE_INSTRUCTOR =
            "CREATE TABLE " + TABLE_INSTRUCTOR + " (" +
                    INSTRUCTOR_COLUMN_ID + " int NOT NULL AUTO_INCREMENT," +
                    INSTRUCTOR_COLUMN_NAME + " varchar(100) UNIQUE," +
                    "PRIMARY KEY (" + INSTRUCTOR_COLUMN_ID + ")" +
                    ");";

    //USER INSTRUCTOR TABLE
    public static final String TABLE_USER_INSTRUCTOR = "userInstructor";
    public static final String USER_INSTRUCTOR_COLUMN_USER_ID = "userId";
    public static final String USER_INSTRUCTOR_COLUMN_INSTRUCTOR_ID = "instructorId";

    public static final String CREATE_TABLE_USER_INSTRUCTOR =
            "CREATE TABLE " + TABLE_USER_INSTRUCTOR + " (" +
                    USER_INSTRUCTOR_COLUMN_USER_ID + " INT NOT NULL, " +
                    USER_INSTRUCTOR_COLUMN_INSTRUCTOR_ID + " INT NOT NULL, " +
                    "PRIMARY KEY (" + USER_INSTRUCTOR_COLUMN_USER_ID + ", " + USER_INSTRUCTOR_COLUMN_INSTRUCTOR_ID + "), " +
                    "FOREIGN KEY (" + USER_INSTRUCTOR_COLUMN_USER_ID + ") " +
                    "REFERENCES " + TABLE_USER + "(" + USER_COLUMN_ID + "), " +
                    "FOREIGN KEY (" + USER_INSTRUCTOR_COLUMN_INSTRUCTOR_ID + ") " +
                    "REFERENCES " + TABLE_INSTRUCTOR + "(" + INSTRUCTOR_COLUMN_ID + ")" +
                    ");";




    //COURSE TABLE
    public static final String TABLE_COURSE = "course";
    public static final String COURSE_COLUMN_ID = "courseId";
    public static final String COURSE_COLUMN_CODE = "courseCode";
    public static final String COURSE_COLUMN_NAME = "courseName";
    public static final String COURSE_COLUMN_INSTRUCTOR_ID = "instructorId";

    public static final String CREATE_TABLE_COURSE =
            "CREATE TABLE " + TABLE_COURSE + " (" +
                    COURSE_COLUMN_ID + " int NOT NULL AUTO_INCREMENT," +
                    COURSE_COLUMN_CODE + " varchar(100)," +
                    COURSE_COLUMN_NAME + " varchar(100)," +
                    COURSE_COLUMN_INSTRUCTOR_ID + " int NOT NULL," +
                    "PRIMARY KEY (" + COURSE_COLUMN_ID + ")," +
                    "FOREIGN KEY (" + COURSE_COLUMN_INSTRUCTOR_ID + ")" +
                        "REFERENCES " + TABLE_INSTRUCTOR + "(" + INSTRUCTOR_COLUMN_ID + ")" +
                    ");";

    //USER COURSE TABLE
    public static final String TABLE_USER_COURSE = "userCourse";
    public static final String USER_COURSE_COLUMN_USER_ID = "userId";
    public static final String USER_COURSE_COLUMN_COURSE_ID = "courseId";

    public static final String CREATE_TABLE_USER_COURSE =
            "CREATE TABLE " + TABLE_USER_COURSE + " (" +
                    USER_COURSE_COLUMN_USER_ID + " int NOT NULL," +
                    USER_COURSE_COLUMN_COURSE_ID + " int NOT NULL," +
                    "PRIMARY KEY (" + USER_COURSE_COLUMN_USER_ID + ", " + USER_COURSE_COLUMN_COURSE_ID + ")," +
                    "FOREIGN KEY (" + USER_COURSE_COLUMN_USER_ID + ")" +
                    "REFERENCES " + TABLE_USER + "(" + USER_COLUMN_ID + ")," +
                    "FOREIGN KEY (" + USER_COURSE_COLUMN_COURSE_ID + ")" +
                    "REFERENCES " + TABLE_COURSE + "(" + COURSE_COLUMN_ID + ")" +
                    ");";



    //PRIORITY TABLE
    public static final String TABLE_PRIORITY = "priority";
    public static final String PRIORITY_COLUMN_ID = "priorityId";
    public static final String PRIORITY_COLUMN_NAME = "priorityName";

    public static final String CREATE_TABLE_PRIORITY =
            "CREATE TABLE " + TABLE_PRIORITY + " (" +
                    PRIORITY_COLUMN_ID + " int NOT NULL AUTO_INCREMENT," +
                    PRIORITY_COLUMN_NAME + " varchar(100) UNIQUE," +
                    "PRIMARY KEY (" + PRIORITY_COLUMN_ID + ")" +
                    ");";

    public static final String INSERT_INFO_PRIORITY =
            "INSERT INTO " + TABLE_PRIORITY + " (" + PRIORITY_COLUMN_NAME + ") VALUES " +
                    "('High'), " +
                    "('Medium'), " +
                    "('Low'); ";



    //TASK TABLE
    public static final String TABLE_TASK = "task";
    public static final String TASK_COLUMN_ID = "taskId";
    public static final String TASK_COLUMN_USER_ID = "userId";
    public static final String TASK_COLUMN_NAME = "taskName";
    public static final String TASK_COLUMN_CATEGORY_ID = "categoryId";
    public static final String TASK_COLUMN_COURSE_ID = "courseId";
    public static final String TASK_COLUMN_DUE_DATE = "dueDate";
    public static final String TASK_COLUMN_PRIORITY_ID = "priorityId";
    public static final String TASK_COLUMN_STATUS = "status";
    public static final String TASK_COLUMN_WEIGHT = "weight";
    public static final String TASK_COLUMN_EVALUATION = "evaluation";


    public static final String CREATE_TABLE_TASK =
            "CREATE TABLE " + TABLE_TASK + " (" +
                    TASK_COLUMN_ID + " int NOT NULL AUTO_INCREMENT," +
                    TASK_COLUMN_USER_ID + " int NOT NULL," +
                    TASK_COLUMN_NAME + " varchar(100)," +
                    TASK_COLUMN_CATEGORY_ID + " int NOT NULL," +
                    TASK_COLUMN_COURSE_ID + " int NOT NULL," +
                    TASK_COLUMN_DUE_DATE + " DATE," +
                    TASK_COLUMN_PRIORITY_ID + " int NOT NULL," +
                    TASK_COLUMN_STATUS + " varchar(20) DEFAULT 'INCOMPLETE'," +
                    TASK_COLUMN_WEIGHT + " int NOT NULL," +
                    TASK_COLUMN_EVALUATION + " int DEFAULT NULL," +
                    "PRIMARY KEY (" + TASK_COLUMN_ID + ")," +
                    "FOREIGN KEY (" + TASK_COLUMN_USER_ID + ")" +
                        "REFERENCES " + TABLE_USER + "(" + USER_COLUMN_ID + ")," +
                    "FOREIGN KEY (" + TASK_COLUMN_CATEGORY_ID + ")" +
                        "REFERENCES " + TABLE_CATEGORY + "(" + CATEGORY_COLUMN_ID + ")," +
                    "FOREIGN KEY (" + TASK_COLUMN_COURSE_ID + ")" +
                        "REFERENCES " + TABLE_COURSE + "(" + COURSE_COLUMN_ID + ")," +
                    "FOREIGN KEY (" + TASK_COLUMN_PRIORITY_ID + ")" +
                        "REFERENCES " + TABLE_PRIORITY + "(" + PRIORITY_COLUMN_ID + ")" +
                    ");";

}