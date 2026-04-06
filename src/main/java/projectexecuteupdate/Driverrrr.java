package projectexecuteupdate;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Driverrrr {
private static String url="jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
//private static String userName="postgres";
//private static String password="123";
	public static void main(String[] args) {
		try {//1st
			Class.forName("org.postgresql.Driver");
			System.out.println("1st step is done");
			System.out.println("class loded is succesfully is the registered");
			//2nd
			Connection conn=DriverManager.getConnection(url);
			System.out.println("established connection");
			//3rd
			Statement statement=conn.createStatement();
			System.out.println("statement Created");
			String sql="INSERT into student values(104,'ameshakeela',21)";
			//String sql="DELETE from student where id=103";
			//4th step
			int res=statement.executeUpdate(sql);
			System.out.println(res);
			if(res!=0)
			{
				System.out.println("data is updated");
			}
			else {
				System.out.println("data not updated");
			}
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
