//20. Write a program to connect to a database and retrieve metadata.

import java.sql.*;

public class pro20 {

    public static void main(String[] args) {

        String dburl = "jdbc:mysql://localhost:3306/java";
        String dbuser = "root";
        String dbpassword = "";

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(dburl, dbuser, dbpassword);

            // Retrieve Database Metadata
            DatabaseMetaData dbmd = con.getMetaData();

            System.out.println("Database Name: " + dbmd.getDatabaseProductName());
            System.out.println("Database Version: " + dbmd.getDatabaseProductVersion());
            System.out.println("Driver Name: " + dbmd.getDriverName());
            System.out.println("Driver Version: " + dbmd.getDriverVersion());
            System.out.println("User Name: " + dbmd.getUserName());
            System.out.println("URL: " + dbmd.getURL());

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}