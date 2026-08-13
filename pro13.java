//13. Write a Program which updates a record of a student by using Prepared Statement.

import java.sql.*;
import java.util.Scanner;

public class pro13 {

    public static void main(String[] args) {

        String dburl = "jdbc:mysql://localhost:3306/java";
        String dbuser = "root";
        String dbpassword = "";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(dburl, dbuser, dbpassword);

            String sql = "UPDATE stud SET course = ?, semester = ? WHERE rollno = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            // Accept input from user
            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Course: ");
            String course = sc.nextLine();

            System.out.print("Enter New Semester: ");
            int sem = sc.nextInt();

            // Set values
            ps.setString(1, course);
            ps.setInt(2, sem);
            ps.setInt(3, roll);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student record updated successfully!");
            } else {
                System.out.println("Student record not found.");
            }

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}