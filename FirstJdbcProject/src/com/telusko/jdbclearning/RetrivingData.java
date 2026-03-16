package com.telusko.jdbclearning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RetrivingData {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		// Establish connection 
		String url = "jdbc:mysql://localhost:3306/jdbclearning";
		String user = "root";
		String password = "Shiv@2002";
		Connection connect = 	DriverManager.getConnection(url, user, password);
		// creating statement object
		 Statement statement = connect.createStatement();
		 
		 // Retriving data from database
		 String sql = "select * from studentinfo ";
		ResultSet rs  = statement.executeQuery(sql);
		
		// proces the Result
		while(rs.next()) {
			System.out.print(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + " " + rs.getString(4) );
		}
		

	}

}
