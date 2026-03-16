package com.telusko.jdbclearning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcUtil {
	static {
		// Loading the Driver
					try {
						Class.forName("com.mysql.cj.jdbc.Driver");
					} catch (ClassNotFoundException e) {
						
						e.printStackTrace();
					}
	}
	// create the connection 
	public static Connection getConnection() throws SQLException {
		// Establish connection 
				String url = "jdbc:mysql://localhost:3306/jdbclearning";
				String user = "root";
				String password = "Shiv@2002";
				   return DriverManager.getConnection(url, user, password);
	}

	public static void  closeConnection(Connection connect , Statement statement) throws SQLException {
		statement.close();
		connect.close();
		
	}
}
