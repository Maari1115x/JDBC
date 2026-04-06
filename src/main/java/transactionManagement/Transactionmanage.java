package transactionManagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;


public class Transactionmanage {
	private static String url="jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
	private static Connection connection;
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			connection=DriverManager.getConnection(url);
			Statement statement=connection.createStatement();
			connection.setAutoCommit(false);
			String sql1="INSERT into flight values(7343,'air-aisa','blr','bbsr')";
			statement.execute(sql1);
			String sql2="INSERT into passenger values(106,'bala',25,7500)";
			statement.execute(sql2);
			String sql3="INSERT into passenger values(105,'kiran',25,7500)";
			statement.execute(sql3);
			Savepoint savepoint=connection.setSavepoint();
			String sql4="INSERT into payment values(9393,'bala','SUCCESS')";
			statement.execute(sql4);
			if(payment.isSuccess())
			{
				System.out.println("payment is done");
				connection.commit();
			}else {
				System.out.println("payment is not done");
				connection.rollback(savepoint);
				connection.commit();
			}
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
