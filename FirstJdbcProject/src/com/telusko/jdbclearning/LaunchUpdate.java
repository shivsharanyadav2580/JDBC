package com.telusko.jdbclearning;
import java.sql.*;

public class LaunchUpdate {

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
		 String sql = "update studentinfo set sname = 'shivsharan'   where id = 2";
		 int rowAfftected = statement.executeUpdate(sql);
		 
		 
		 
		 
		// process the result
		 if(rowAfftected == 0) {
			 System.out.print("Unable to insert the data ");
		 }
		 else {
			 System.out.print("update succesfully");
		 }
		 
		 // close the resource
			statement.close();
			connect.close();
		
		
		

	}

}
