//10.  Write a program which accepts empno from the user and displays the corresponding employee record.

import java.sql.*;
import java.util.Scanner;

public class pro10 {

    public static void main(String[] args) {

        String dburl = "jdbc:mysql://localhost:3306/java";
        String dbuser = "root";
        String dbpassword = "";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(dburl, dbuser, dbpassword);

            Statement stmt = con.createStatement();

            System.out.print("Enter Employee Number: ");
            int empno = sc.nextInt();

            String sql = "SELECT * FROM emp WHERE empno = " + empno;

            ResultSet rs = stmt.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Employee No: " + rs.getInt("empno"));
                System.out.println("Name: " + rs.getString("empnm"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("City: " + rs.getString("city"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));
            } else {
                System.out.println("Employee not found.");
            }

            rs.close();
            stmt.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}