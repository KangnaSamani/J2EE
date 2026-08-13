//19. Write a program that performs CRUD operation on product table having fields like pid, productname, price and quatity.

import java.sql.*;
import java.util.Scanner;

public class pro19{

    public static void main(String[] args){

        String dburl = "jdbc:mysql://localhost:3306/java";
        String dbuser = "root";
        String dbpassword = "";

        Scanner sc = new Scanner(System.in);

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(dburl, dbuser, dbpassword);

            while(true){
                System.out.println("\n1. Insert Product");
                System.out.println("2. Display Product");
                System.out.println("3. Update Product");
                System.out.println("4. Delete Product");
                System.out.println("5. Exit");
                System.out.println("Enter your choice: ");

                int ch = sc.nextInt();

                switch(ch){
                    case 1:
                        String insert = "INSERT INTO product VALUES (?, ?, ?, ?)";
                        PreparedStatement ps1 = con.prepareStatement(insert);

                        System.out.print("Enter Product ID: ");
                        ps1.setInt(1, sc.nextInt());
                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        ps1.setString(2, sc.nextLine());

                        System.out.print("Enter Price: ");
                        ps1.setDouble(3, sc.nextDouble());

                        System.out.print("Enter Quantity: ");
                        ps1.setInt(4, sc.nextInt());

                        ps1.executeUpdate();
                        System.out.println("Product Inserted Successfully!");
                        ps1.close();
                        break;
                    
                    case 2:
                        Statement stmt = con.createStatement();
                        ResultSet rs = stmt.executeQuery("SELECT * FROM product");

                        while (rs.next()) {
                            System.out.println("PID: " + rs.getInt("pid"));
                            System.out.println("Product Name: " + rs.getString("productname"));
                            System.out.println("Price: " + rs.getDouble("price"));
                            System.out.println("Quantity: " + rs.getInt("quantity"));
                            System.out.println();
                        }

                        rs.close();
                        stmt.close();
                        break;

                    case 3:
                        String update = "UPDATE product SET price = ?, quantity = ? WHERE pid = ?";
                        PreparedStatement ps2 = con.prepareStatement(update);

                        System.out.print("Enter Product ID: ");
                        int pid = sc.nextInt();

                        System.out.print("Enter New Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter New Quantity: ");
                        int qty = sc.nextInt();

                        ps2.setDouble(1, price);
                        ps2.setInt(2, qty);
                        ps2.setInt(3, pid);

                        int rows = ps2.executeUpdate();
                        if (rows > 0)
                            System.out.println("Product Updated Successfully!");
                        else
                            System.out.println("Product Not Found!");

                        ps2.close();
                        break;

                    case 4:
                        String delete = "DELETE FROM product WHERE pid = ?";
                        PreparedStatement ps3 = con.prepareStatement(delete);

                        System.out.print("Enter Product ID: ");
                        ps3.setInt(1, sc.nextInt());

                        int d = ps3.executeUpdate();
                        if (d > 0)
                            System.out.println("Product Deleted Successfully!");
                        else
                            System.out.println("Product Not Found!");

                        ps3.close();
                        break;

                    case 5:
                        con.close();
                        sc.close();
                        System.out.println("Program Ended.");
                        return;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}