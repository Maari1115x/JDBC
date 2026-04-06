package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import entity.student;

public class StudentService {
	
	
	private static String url="jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
	private static Connection connection;
	static {
		try {
			Class.forName("org.postgresql.Driver");
			connection=DriverManager.getConnection(url);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

public int save(student st)
{
	int res=0;
	String sql="INSERT into student values(?,?,?)";
	
	try {
	PreparedStatement pstm=connection.prepareStatement(sql);
	pstm.setInt(1, st.getId());
	pstm.setString(2, st.getSname());
pstm.setInt(3, st.getAge());
	
	
	

	res=pstm.executeUpdate();
	if(res!=0) {
		System.out.println("data saved");
	}
	
	
	}catch(SQLException e)
	{e.printStackTrace();
	}
	return res;
}
	public List<student>fetchAll(){
		List<student> list=new ArrayList<student>();
		String sql="SELECT * from student";
		try {
		Statement stm=connection.createStatement();
		ResultSet rs=stm.executeQuery(sql);
		while(rs.next())
		{
			list.add(new student(rs.getInt(1),
					rs.getString(2),
					rs.getInt(3)));
		}
	}catch(SQLException e)
		{e.printStackTrace();
		
		}
		return list;
	}
		public int delete(int id)
		{
			int res=0;
			String sql="DELETE from student where id=?";
			try {
			PreparedStatement pstm=connection.prepareStatement(sql);
			pstm.setInt(1,id);
			res=pstm.executeUpdate();
			}catch(SQLException e)
			{
			  e.printStackTrace();
			}
			return res;
		}
		public boolean exitss()
		
		{
			boolean flag=false;
			
		try {
			connection.close();
			 flag=true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return flag;
		
		
		}
		public static int update( student st) {
			
			int res=0;
			String sql="UPDATE student set sname=?,age=? where id=?";
			try {
			PreparedStatement pstm=connection.prepareStatement(sql);
			
			pstm.setString(1, st.getSname());
			pstm.setInt(2,st.getAge());
			pstm.setInt(3,st.getId());
			
			res=pstm.executeUpdate();
			
			if(res>0) {
				System.out.println("data updated");
			}else {
				System.out.println("data not updated");
			}
			
			}catch(SQLException e) {
				e.printStackTrace();
			}
			return res;
			
		
		
	

	
}

	
}
