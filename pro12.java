//12. Write a Program which inserts a record of a student by using Prepared Statement.

import java.sql.*;
import java.util.Scanner;

public class pro12 {

    public static void main(String[] args) {

        String dburl = "jdbc:mysql://localhost:3306/java";
        String dbuser = "root";
        String dbpassword = "";

        Scanner sc = new Scanner(System.in);

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(dburl, dbuser, dbpassword);

            // SQL Query with PreparedStatement
            String sql = "INSERT INTO stud (rollno, firstname, lastname, course, semester) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            // Accept input from user
            System.out.print("Enter Roll No: ");
            ps.setInt(1, sc.nextInt());
            sc.nextLine();

            System.out.print("Enter First Name: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter Last Name: ");
            ps.setString(3, sc.nextLine());

            System.out.print("Enter Course: ");
            ps.setString(4, sc.nextLine());

            System.out.print("Enter Semester: ");
            ps.setInt(5, sc.nextInt());

            // Execute Query
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student record inserted successfully!");
            } else {
                System.out.println("Insertion failed.");
            }

            // Close resources
            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}