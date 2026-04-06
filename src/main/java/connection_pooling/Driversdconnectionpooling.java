package connection_pooling;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Driversdconnectionpooling {

	public static void main(String[] args) {
		Connection con=ConnectionPooling01.getconnection();
		try {
			Statement st=con.createStatement();
			st.executeUpdate("INSERT INTO student VALUES(6,'santhosh',90)");
			System.out.print("inserting values task completed sucessfully");
			
			ConnectionPooling01.reciveconnection(con);
		} catch (SQLException e) {
			
			e.printStackTrace();
		}

	}

}
