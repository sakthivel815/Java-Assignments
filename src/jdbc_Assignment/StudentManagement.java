package jdbc_Assignment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class StudentManagement {

    String create = "create table student("
            + "id int primary key,"
            + "name varchar(50),"
            + "age int,"
            + "course varchar(50)"
            + ")";

    String insert = "insert into student(id,name,age,course) values(?,?,?,?)";

    Dbconnection dbconnection = new Dbconnection();
    Connection conn = dbconnection.dbconnection();

    Scanner sc = new Scanner(System.in);

    public void createtable() {
        try {
            Statement st = conn.createStatement();
            st.executeUpdate(create);
            System.out.println("Student table created");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void insertstudent() {

        for (int i = 1; i <= 3; i++) {

            System.out.println("---Enter Student Details---");

            System.out.println("Enter student id");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter student name");
            String name = sc.nextLine();

            System.out.println("Enter student age");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter student course");
            String course = sc.nextLine();

            try {
                PreparedStatement ps = conn.prepareStatement(insert);

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setInt(3, age);
                ps.setString(4, course);

                int row = ps.executeUpdate();

                if (row == 1) {
                    System.out.println("Student inserted successfully");
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {

        StudentManagement student = new StudentManagement();

        Scanner sc = new Scanner(System.in);

        int choice = 0;

        do {
            System.out.println("---Student Management---");
            System.out.println("1. Create student table");
            System.out.println("2. Insert 3 student records");
            System.out.println("0. Exit");

            System.out.print("Enter your option: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                student.createtable();
                break;

            case 2:
                student.insertstudent();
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

