package project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Driverrrrr {
private static String url="jdbc:postgresql://localhost:5432/school";
private static String userName="postgres";
private static String password="123";
	public static void main(String[] args) {
		try {//1st
			Class.forName("org.postgresql.Driver");
			System.out.println("1st step is done");
			System.out.println("class loded is succesfully is the registered");
			//2nd
			Connection conn=DriverManager.getConnection(url, userName, password);
			System.out.println("established connection");
			//3rd
			Statement statement=conn.createStatement();
			System.out.println("statement Created");
			String sql="INSERT into student values(103,'ameen',21)";
			//4th step
			statement.execute(sql);
			System.out.println("executed");
			//5th step
			conn.close();
			System.out.println("connection closed");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			
			e.printStackTrace();
		}

	}

}
