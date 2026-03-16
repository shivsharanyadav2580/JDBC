package com.telusko.jdbclearning;
import java.sql.*;

public class LaunchJDBC {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// Load and register
		Class.forName("com.mysql.cj.jdbc.Driver");
		// Establish connection 
		String url = "jdbc:mysql://localhost:3306/jdbclearning";
		String user = "root";
		String password = "Shiv@2002";
		
		
	Connection connect = 	DriverManager.getConnection(url, user, password);
	// creating statement object
	 Statement statement = connect.createStatement();
	 // execute the query
	 String sql = "INSERT INTO studentinfo(id , sname , age , scity) VALUES(7 , 'shreyash' , 19 , 'Modinagar')";
	 int rowAfftected = statement.executeUpdate(sql);
	 System.out.println(rowAfftected);
	
	 // process the result
	 if(rowAfftected == 0) {
		 System.out.print("Unable to insert the data ");
	 }
	 else {
		 System.out.print("Insert succesfully");
	 }
	 
	 // close the resource
		statement.close();
		connect.close();
		
	}

	

}
