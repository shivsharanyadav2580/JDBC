package com.telusko.jdbclearning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteOperation {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		// Establish connection 
		String url = "jdbc:mysql://localhost:3306/jdbclearning";
		String user = "root";
		String password = "Shiv@2002";
		Connection connect = 	DriverManager.getConnection(url, user, password);
		// creating statement object
		 Statement statement = connect.createStatement();
		 
		 //  executeQuery
		 String sql = "delete from studentinfo where id = 2";
		int rowAffected =  statement.executeUpdate(sql);
		
		// process the result
		if(rowAffected == 0) {
			System.out.print("row not delete");
		}
		else {
			System.out.println("Data delet succesfully");
		}
	}
}
		 
		 
	
	
	


