//8. Write a program to display the employee with the highest salary.

import java.sql.*;

public class pro8{

    public static void main(String[] args){

        String dburl = "jdbc:mysql://localhost:3306/java";
        String dbuser = "root";
        String dbpassword = "";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(dburl, dbuser, dbpassword);

            Statement stmt = con.createStatement();

            String sql = "SELECT * FROM emp ORDER BY salary DESC LIMIT 1";

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println("Employee No: " + rs.getInt("empno"));
                System.out.println("Name: " + rs.getString("empnm"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("City: " + rs.getString("city"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println();
            }

            rs.close();
            stmt.close();
            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}