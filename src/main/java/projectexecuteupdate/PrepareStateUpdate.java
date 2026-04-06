package projectexecuteupdate;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PrepareStateUpdate {
	private static String url="jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			Connection conn=DriverManager.getConnection(url);
			//String sql="INSERT into student values(?,?,?)";
			String sql="UPDATE student set sname=? where id=?";
			PreparedStatement pstm=conn.prepareStatement(sql);
//			pstm.setInt(1, 105);
//			pstm.setString(2, "murgan");
//			pstm.setInt(3, 25);
			pstm.setString(1, "ayyappa");
			pstm.setInt(2, 104);
			int res=pstm.executeUpdate();
			if(res!=0)
			{
				System.out.println("data Updated");
			}
			else {
				System.out.println("data not Updated");
			}
			conn.close();
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
