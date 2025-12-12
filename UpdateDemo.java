package in.sp.update;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateDemo {

	public static void main(String[] args) throws Exception {
		
		
		String city1="Hyderabad";
		String email1="savi@gmail.com";
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Loaded");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","root123");
		System.out.println("Connection Established");
		PreparedStatement ps=con.prepareStatement("update register set city=? where email=?");
		ps.setString(1, city1);
		ps.setString(2, email1);
		
		int result=ps.executeUpdate();
		if(result>0) {
			System.out.println("City Updated Successfully...!!");
		}
		else
		{
			System.out.println("Updation in terminated...!!");
		}
		
	
	}

}
