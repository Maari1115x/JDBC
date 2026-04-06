package connection_pooling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPooling01 {
	private static String url="jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
	private static Connection connection;
	private static List<Connection>pool=new ArrayList<Connection>();


static {
	try {
		Class.forName("org.postgresql.Driver");
		connection=DriverManager.getConnection(url);
		
		for (int i = 0; i <=5; i++) {
			pool.add(connection);
			
			
		}
		
	} catch (ClassNotFoundException e) {
		
		e.printStackTrace();
	} catch (SQLException e) {
		
		e.printStackTrace();
	}
}
public static Connection getconnection() {
	if(!pool.isEmpty()) {
		return pool.remove(0);
		
	}else {
		try {
		connection=DriverManager.getConnection(url);
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
	return connection;
}
public static void reciveconnection(Connection con) {
	
	if(con!=null) {
		pool.add(con);
		
		
	}
	
}

}
