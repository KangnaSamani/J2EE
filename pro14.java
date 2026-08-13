//14. Write a Program to delete a record of a student whose rollno is given by the user.

import java.sql.*;
import java.util.Scanner;

public class pro14 {

    public static void main(String[] args) {

        String dburl = "jdbc:mysql://localhost:3306/java";
        String dbuser = "root";
        String dbpassword = "";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(dburl, dbuser, dbpassword);

            String sql = "DELETE FROM stud WHERE rollno = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            // Accept Roll Number from User
            System.out.print("Enter Roll No to Delete: ");
            int roll = sc.nextInt();

            // Set value
            ps.setInt(1, roll);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student record deleted successfully!");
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