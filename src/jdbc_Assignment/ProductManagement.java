package jdbc_Assignment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class ProductManagement {

    String create = "create table product("
            + "product_id int primary key,"
            + "product_name varchar(100),"
            + "price double,"
            + "quantity int"
            + ")";

    String insert = "insert into product(product_id,product_name,price,quantity) values(?,?,?,?)";

    Dbconnection dbconnection = new Dbconnection();
    Connection conn = dbconnection.dbconnection();

    Scanner sc = new Scanner(System.in);

    public void createtable() {
        try {
            Statement st = conn.createStatement();
            st.executeUpdate(create);
            System.out.println("Product table created");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void insertproduct() {

        System.out.println("---Add Product Details---");

        System.out.println("Enter product id");
        int product_id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter product name");
        String product_name = sc.nextLine();

        System.out.println("Enter product price");
        double price = sc.nextDouble();

        System.out.println("Enter product quantity");
        int quantity = sc.nextInt();

        try {
            PreparedStatement ps = conn.prepareStatement(insert);

            ps.setInt(1, product_id);
            ps.setString(2, product_name);
            ps.setDouble(3, price);
            ps.setInt(4, quantity);

            int row = ps.executeUpdate();

            if (row == 1) {
                System.out.println("Product added successfully");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        ProductManagement product = new ProductManagement();

        Scanner sc = new Scanner(System.in);

        int choice = 0;

        do {
            System.out.println("---Product Management---");
            System.out.println("1. Create product table");
            System.out.println("2. Insert product details");
            System.out.println("0. Exit");

            System.out.print("Enter your option: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                product.createtable();
                break;

            case 2:
                product.insertproduct();
                break;

            case 0:
                System.out.println("Exit...");
                break;

            default:
                System.out.println("Incorrect option");
            }

        } while (choice != 0);
        sc.close();
    }
}

