package com.telusko.jdbclearning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class CudeUsingExecute {
	public static void main(String[] args)  {
		Connection connect = null;
		Statement statement = null;
		try {
		connect = 	jdbcUtil.getConnection();			
		
		
		// creating statement object
		  statement = connect.createStatement();
		 
		 // execute the query 
		 
//		 String sql = "select * from studentinfo";
		 String sql = "update studentinfo set age = 25  where id = 3";
		 boolean status =  statement.execute(sql);
		 
		 
		 if(status == true) {
			 System.out.println("if block");
			 
			 // select query
		ResultSet rs 	=  statement.getResultSet();
	
		while(rs.next()) {
			System.out.print(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + rs.getString(4));
			
		}
			 
			 
		 }
		 else {
			 // non select query
			 System.out.println("else block");
			int row = statement.getUpdateCount();
			if(row == 0) {
				System.out.println("Opeartion fail");
			}
			else {
				System.out.print("Operation succesfull" );
			}
		 }
		}
			// close the connection
			
			
		
	 
	catch(Exception e) {
		e.printStackTrace();
	}
			finally {
				try {
					jdbcUtil.closeConnection(connect, statement);
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		 

}
}
