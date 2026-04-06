package projectexecuteupdate;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ExecuteBatchInsert {

	private static String url="jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			Connection conn=DriverManager.getConnection(url);
			String sql="INSERT into student values(?,?,?)";
			//String sql="UPDATE student set name=? where id=?";
			//String sql= "delete from student where id=?";
			PreparedStatement pstm=conn.prepareStatement(sql);
//			pstm.setInt(1, 105);
//			pstm.setString(2, "murgan");
//			pstm.setInt(3, 25);
			//pstm.setInt(1, 103);
			pstm.setInt(1,206);
			pstm.setString(2, "krishna");
			pstm.setInt(3, 30);
			pstm.addBatch();
			pstm.setInt(1,205);
			pstm.setString(2, "kranthi deva");
			pstm.setInt(3, 30);
			pstm.addBatch();
			pstm.setInt(1,204);
			pstm.setString(2, "harishava");
			pstm.setInt(3, 30);
			pstm.addBatch();
			pstm.setInt(1,101 );
			pstm.setString(2, "ephrahim");
			pstm.setInt(3, 21);
			
			int[]executeBatch=pstm.executeBatch();
			for(int i=0;i<executeBatch.length;i++)
			{
				System.out.println(executeBatch[i]);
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
