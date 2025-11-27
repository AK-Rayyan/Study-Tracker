package org.example.studytracker.Database;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

import static org.example.studytracker.Database.DBConst.*;

public class Database {

    private static Database instance;
    private Connection connection;
    private static final File file = new File("src/main/resources/Database.txt");
    private static ArrayList<String> dbArray = new ArrayList<>();

    static {
        try {
            Scanner read = new Scanner(file);

            while (read.hasNextLine()) {
                dbArray.add(read.nextLine());
            }

            read.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private Database() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager
                    .getConnection("jdbc:mysql://localhost/" + dbArray.get(0) + "?serverTimezone=UTC",
                            dbArray.get(1),
                            dbArray.get(2));
            System.out.println("Created connection");

            // User
            createTable(TABLE_USER, CREATE_TABLE_USER, connection);

            // Category
            createTable(TABLE_CATEGORY, CREATE_TABLE_CATEGORY, connection);
            insertInfo(TABLE_CATEGORY, INSERT_INFO_CATEGORY, connection);
            createTable(TABLE_USER_CATEGORY, CREATE_TABLE_USER_CATEGORY, connection);

            // Instructor
            createTable(TABLE_INSTRUCTOR, CREATE_TABLE_INSTRUCTOR, connection);
            createTable(TABLE_USER_INSTRUCTOR, CREATE_TABLE_USER_INSTRUCTOR, connection);

            // Course
            createTable(TABLE_COURSE, CREATE_TABLE_COURSE, connection);
            createTable(TABLE_USER_COURSE, CREATE_TABLE_USER_COURSE, connection);

            // Priority
            createTable(TABLE_PRIORITY, CREATE_TABLE_PRIORITY, connection);
            insertInfo(TABLE_PRIORITY, INSERT_INFO_PRIORITY, connection);

            // Task
            createTable(TABLE_TASK, CREATE_TABLE_TASK, connection);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Database getInstance() {
        if(instance == null){
            instance = new Database();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }


    public void createTable(String tableName, String tableQuery, Connection connection) throws SQLException {
        Statement createTable;
        DatabaseMetaData md = connection.getMetaData();

        ResultSet resultSet = md.getTables(dbArray.get(0), null, tableName, null);
        if (resultSet.next()) {
            System.out.println("Table " + tableName + " already exists");
        } else {
            createTable = connection.createStatement();
            createTable.execute(tableQuery);
            System.out.println("Table " + tableName + " created");
        }
    }

    public void insertInfo(String tableName, String tableQuery, Connection connection) throws SQLException {
        String countQuery = "SELECT COUNT(*) FROM " + tableName;
        int rowCount = 0;

        try (Statement statement = connection.createStatement()) {

            ResultSet resultSet = statement.executeQuery(countQuery);

            if (resultSet.next()) {
               rowCount = resultSet.getInt(1);
            }

            if (rowCount == 0) {
                statement.executeUpdate(tableQuery);
                System.out.println("Initial categories inserted successfully.");
            } else {
                System.out.println(tableName + " table already populated.");
            }
        }

    }

 }
