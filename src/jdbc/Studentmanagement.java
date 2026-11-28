//package jdbc;
//
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.SQLException;
//
//import dbconnection.Dbconnection;
//
//
//public class Dbconnection {
//
//		String url="jdbc:mysql://localhost:3306/productdatabase";
//		String username="root";
//		String password="sakthi@2005";
//		
//		public Connection dbconnection() {
//			
//			Connection conn=null;
//			try {
//				conn=DriverManager.getConnection(url, username, password);
//			} catch (SQLException e) {
//				// TODO Auto-generated catch block
//				System.out.println(e.getMessage());
//			}
//			return conn;
//		}
//		
//		public static void main(String args[]) {
//			
//			Dbconnection dbconnection=new Dbconnection();
//			System.out.println(dbconnection.dbconnection());
//		}
//}
//
//
//    
//            // SQL query
//            String query = "INSERT INTO student VALUES (?, ?, ?, ?)";
//
//            PreparedStatement ps = con.prepareStatement(query);
//
//            // Student 1
//            ps.setInt(1, 1);
//            ps.setString(2, "Anand");
//            ps.setInt(3, 22);
//            ps.setString(4, "Java");
//
//            ps.executeUpdate();
//            System.out.println("Student inserted successfully");
//
//            // Student 2
//            ps.setInt(1, 2);
//            ps.setString(2, "Arun");
//            ps.setInt(3, 21);
//            ps.setString(4, "Python");
//
//            ps.executeUpdate();
//            System.out.println("Student inserted successfully");
//
//            // Student 3
//            ps.setInt(1, 3);
//            ps.setString(2, "Priya");
//            ps.setInt(3, 23);
//            ps.setString(4, "Full Stack");
//
//            ps.executeUpdate();
//            System.out.println("Student inserted successfully");
//
//            // Close connection
//            ps.close();
//            con.close();
//
//        } catch (Exception e) {
//            System.out.println(e);
//        }
//    }
//}
//
