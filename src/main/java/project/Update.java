package project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Update {
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String password="123";
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver Loaded and Registered");
			Connection connection=DriverManager.getConnection(url, user, password);
			System.out.println("Connected");
			Statement statement=connection.createStatement();
			System.out.println("System Created");
			String sql="UPDATE student set age=25 where id=101";
			statement.execute(sql);
			System.out.println("Executed");
			connection.close();
			System.out.println("Connection closed");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
