package databasetest;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseTest {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3307/databasedb";
        String user = "student1";
        String password = "pass";

        try {
            Connection conn =
                DriverManager.getConnection(
                    url, user, password);

            System.out.println(
                "Connection Successful!");

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}