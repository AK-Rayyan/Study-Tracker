package org.example.studytracker.Database;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.Scanner;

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

 }
