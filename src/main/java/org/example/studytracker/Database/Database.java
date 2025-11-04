package org.example.studytracker.Database;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

import static org.example.studytracker.Database.DBConst.CREATE_TABLE_USER;
import static org.example.studytracker.Database.DBConst.TABLE_USER;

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

            createTable(TABLE_USER, CREATE_TABLE_USER, connection);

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

 }
