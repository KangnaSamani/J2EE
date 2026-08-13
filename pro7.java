//7. Write a program to count the number of employees in the table.

import java.sql.*;

public class pro7 {

    public static void main(String[] args) {

        String dburl = "jdbc:mysql://localhost:3306/java";
        String dbuser = "root";
        String dbpassword = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(dburl, dbuser, dbpassword);

            Statement stmt = con.createStatement();

            String sql = "SELECT COUNT(*) FROM emp";

            ResultSet rs = stmt.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Total Number of Employees: " + rs.getInt(1));
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}