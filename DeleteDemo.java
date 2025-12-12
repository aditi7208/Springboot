package in.sp.delete;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteDemo {

	public static void main(String[] args) throws Exception {
		
		
		String city1="Delhi";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Loaded");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","root123");
		System.out.println("Connection Established");
		PreparedStatement ps=con.prepareStatement("delete from register where city=?");
		ps.setString(1, city1);
		
		int result=ps.executeUpdate();
		if(result>0) {
			System.out.println("Entry deleted Successfully..!!");
		}
		else
		{
			System.out.println("Error..!!");
		}
		
	
	}

}
