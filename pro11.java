//11.  Write a program which accepts a department name from the user and displays the employee name along with their designation.

import java.sql.*;
import java.util.Scanner;

public class pro11 {

    public static void main(String[] args) {

        String dburl = "jdbc:mysql://localhost:3306/java";
        String dbuser = "root";
        String dbpassword = "";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(dburl, dbuser, dbpassword);

            Statement stmt = con.createStatement();

            System.out.print("Enter Department Name: ");
            String dept = sc.nextLine();

            String sql = "SELECT empnm, designation FROM emp WHERE department = '" + dept + "'";

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println("Employee Name: " + rs.getString("empnm"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println();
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