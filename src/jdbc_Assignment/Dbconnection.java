package jdbc_Assignment;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection {

		String url="jdbc:mysql://localhost:3306/productdatabase";
		String username="root";
		String password="sakthi@2005";
		
		public Connection dbconnection() {
			
			Connection conn=null;
			try {
				conn=DriverManager.getConnection(url, username, password);
			} catch (SQLException e) {
				
				System.out.println(e.getMessage());
			}
			return conn;
		}
		
}

//		public static void main(String args[]) {
//			
//			Dbconnection dbconnection=new Dbconnection();
//			System.out.println(dbconnection.dbconnection());
//		}
//}

