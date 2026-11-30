package jdbc_Assignment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeeManagement {

    String create = "create table employee("
            + "emp_id int primary key,"
            + "emp_name varchar(50),"
            + "salary double,"
            + "department varchar(50)"
            + ")";

    String insert = "insert into employee(emp_id,emp_name,salary,department) values(?,?,?,?)";

    Dbconnection dbconnection = new Dbconnection();
    Connection conn = dbconnection.dbconnection();

    Scanner sc = new Scanner(System.in);

    public void createtable() {
        try {
            Statement st = conn.createStatement();
            st.executeUpdate(create);
            System.out.println("Employee table created");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void insertemployee() {

        for (int i = 1; i <= 3; i++) {

            System.out.println("---Enter Employee Details---");

            System.out.println("Enter employee id");
            int emp_id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter employee name");
            String emp_name = sc.nextLine();

            System.out.println("Enter employee salary");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.println("Enter employee department");
            String department = sc.nextLine();

            try {
                PreparedStatement ps = conn.prepareStatement(insert);

                ps.setInt(1, emp_id);
                ps.setString(2, emp_name);
                ps.setDouble(3, salary);
                ps.setString(4, department);

                int row = ps.executeUpdate();

                if (row == 1) {
                    System.out.println("Employee ID: " + emp_id);
                    System.out.println("Employee Name: " + emp_name);
                    System.out.println("Employee inserted successfully");
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {

        EmployeeManagement employee = new EmployeeManagement();

        Scanner sc = new Scanner(System.in);

        int choice = 0;

        do {
            System.out.println("---Employee Management---");
            System.out.println("1. Create employee table");
            System.out.println("2. Insert 3 employee records");
            System.out.println("0. Exit");

            System.out.print("Enter your option: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                employee.createtable();
                break;

            case 2:
                employee.insertemployee();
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

