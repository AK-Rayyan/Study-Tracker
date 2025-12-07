package org.example.studytracker.Database;

import javafx.scene.control.TextInputDialog;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

import static org.example.studytracker.Database.DBConst.*;

/**
 * Singleton class responsible for managing the database connection and
 * initializing database tables for the StudyTracker application.
 * <p>
 * This class reads database credentials from a file, establishes a MySQL
 * connection, and creates necessary tables if they do not already exist.
 * It also inserts initial data for certain tables, such as {@code Category}
 * and {@code Priority}.
 */
public class Database {

    /** The singleton instance of the Database. */
    private static Database instance;

    /** The JDBC connection to the database. */
    private Connection connection;

    /** File containing database name, username, and password. */
    private static final File file = new File("src/main/resources/Database.txt");

    /** Stores database credentials read from the file. */
    private static ArrayList<String> dbArray = new ArrayList<>();

    static {
        try {
            if (!file.exists()) {
                createDatabaseFile();
            }

            Scanner read = new Scanner(file);
            while (read.hasNextLine()) {
                dbArray.add(read.nextLine());
            }
            read.close();

            if (dbArray.size() < 3) {
                file.delete();
                createDatabaseFile();
                throw new RuntimeException("Database.txt is missing required fields.");
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize database credentials", e);
        }
    }

    /**
     * Private constructor for the singleton pattern.
     * <p>
     * Establishes a JDBC connection, creates tables if they do not exist,
     * and inserts initial data where required.
     */
    private Database() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost/" + dbArray.get(0) + "?serverTimezone=UTC",
                    dbArray.get(1),
                    dbArray.get(2)
            );
            System.out.println("Created connection");

            // Initialize tables
            createTable(TABLE_USER, CREATE_TABLE_USER, connection);

            createTable(TABLE_CATEGORY, CREATE_TABLE_CATEGORY, connection);
            insertInfo(TABLE_CATEGORY, INSERT_INFO_CATEGORY, connection);
            createTable(TABLE_USER_CATEGORY, CREATE_TABLE_USER_CATEGORY, connection);

            createTable(TABLE_INSTRUCTOR, CREATE_TABLE_INSTRUCTOR, connection);
            createTable(TABLE_USER_INSTRUCTOR, CREATE_TABLE_USER_INSTRUCTOR, connection);

            createTable(TABLE_COURSE, CREATE_TABLE_COURSE, connection);
            createTable(TABLE_USER_COURSE, CREATE_TABLE_USER_COURSE, connection);

            createTable(TABLE_PRIORITY, CREATE_TABLE_PRIORITY, connection);
            insertInfo(TABLE_PRIORITY, INSERT_INFO_PRIORITY, connection);

            createTable(TABLE_TASK, CREATE_TABLE_TASK, connection);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns the singleton instance of the {@code Database}.
     *
     * @return the single instance of the Database
     */
    public static Database getInstance() {
        if(instance == null){
            instance = new Database();
        }
        return instance;
    }

    /**
     * Returns the JDBC {@link Connection} managed by this class.
     *
     * @return the database connection
     */
    public Connection getConnection() {
        return connection;
    }

    /**
     * Creates a table in the database if it does not already exist.
     *
     * @param tableName  the name of the table
     * @param tableQuery the SQL statement to create the table
     * @param connection the JDBC connection to use
     * @throws SQLException if a database access error occurs
     */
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

    /**
     * Inserts initial data into a table if it is empty.
     *
     * @param tableName  the name of the table
     * @param tableQuery the SQL statement to insert initial data
     * @param connection the JDBC connection to use
     * @throws SQLException if a database access error occurs
     */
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
                System.out.println("Initial data inserted into " + tableName + " successfully.");
            } else {
                System.out.println(tableName + " table already populated.");
            }
        }
    }

    //prompt user if Database.txt does not exist
    private static String prompt(String message) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Database Setup");
        dialog.setHeaderText(null);
        dialog.setContentText(message);

        return dialog.showAndWait().orElseThrow(
                () -> new RuntimeException("User cancelled database setup")
        );
    }

    //method to create database textfile
    private static void createDatabaseFile() throws IOException {
        System.out.println("Database.txt not found — creating a new one.");

        String dbName = prompt("Enter Database Name:");
        String dbUser = prompt("Enter Database Username:");
        String dbPass = prompt("Enter Database Password:");

        try (PrintWriter writer = new PrintWriter(file)) {
            writer.println(dbName);
            writer.println(dbUser);
            writer.println(dbPass);
        }

        System.out.println("Database.txt created successfully.");
    }

}
