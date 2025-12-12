package in.sp.insert;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertDemo {

	@SuppressWarnings("unused")
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

//		String name="Priya";
//		String email="priya123@gmail.com";
//		String password="priya@123";
//		String gender="F";
//		String city="Mumbai";
//		Class.forName("com.mysql.cj.jdbc.Driver");
//		System.out.println("Driver Loaded");
		
		String name;
		String email;
		String password;
		String gender;
		String city;
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","root123");
		System.out.println("Connection Established...!!");
//		PreparedStatement ps=con.prepareStatement("Insert into register values('Aditi','aditi123@gmail.com','aditi123','F','Pune')");
//		PreparedStatement ps=con.prepareStatement("Insert into register values('"+name+"','"+email+"','"+password+"','"+gender+"','"+city+"')");
		PreparedStatement ps=con.prepareStatement("Insert into register values(?,?,?,?,?)");
		ps.setString(1,"Savi");
		ps.setString(2,"savi@gmail.com");
		ps.setString(3,"savi@123");
		ps.setString(4, "F");
		ps.setString(5,"Kolkata");
		int i=ps.executeUpdate();
		if(i>0) 
		{
			System.out.println("Data Inserted Successfully...!!");
		}
		else
		{
			System.out.println("Data haven't got Inserted ...!!");
		}
	}

}
