//1. Write a program to insert a record of an employee into the emp table.

import java.sql.*;
import java.util.Scanner;

public class pro1 {

    public static void main(String[] args) {

        // Database connection details
        String dburl = "jdbc:mysql://localhost:3306/java";
        String dbuser = "root";
        String dbpassword = "";   // your MySQL password

        Scanner sc = new Scanner(System.in);

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection con = DriverManager.getConnection(dburl, dbuser, dbpassword);

            Statement stmt = con.createStatement();

            // Take input from user
            //sc.nextLine(); consume newline

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Designation: ");
            String des = sc.nextLine();

            System.out.print("Enter City: ");
            String city = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Department: ");
            String dep = sc.nextLine();

            String sql = "INSERT INTO emp (empnm, designation, city, salary, department) VALUES ('"
                    + name + "', '" + des + "', '" + city + "', "
                    + salary + ", '" + dep + "')";
            
            // Execute query
            int rows = stmt.executeUpdate(sql);

            if (rows > 0) {
                System.out.println("Employee record inserted successfully!");
            } else {
                System.out.println("Insertion failed.");
            }

            // Close resources
            stmt.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}