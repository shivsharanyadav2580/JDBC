package com.telusko.jdbclearning;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class PrepareStatementInJdbc {
	public static void main(String[] args)  {
		Connection connect = null;
		Statement statement ;
		PreparedStatement stmt = null;
		
		try {
		connect = 	jdbcUtil.getConnection();			
		
		
		String query = "insert into studentinfo(id , sname , age , scity) values(? , ? ,? ,?)";
		 // creating statement object
//		  statement = connect.createStatement();
		// prepare statement
		 stmt   = connect.prepareStatement(query);
		 
		 System.out.print("Please enter the details to store the DB");
		  Scanner sc = new Scanner(System.in);
		  System.out.println("enter your id");
		  Integer id = sc.nextInt()
;
		  System.out.println("Enter your name");
		  String name = sc.next();
		  
		  
		  
		  System.out.println("Enter your age ");
		  Integer age = sc.nextInt();
		  
		  System.out.println("Enter your city");
		  String city = sc.next();
		  
		  
		 // execute the query 
		  stmt.setInt(1, id);
		  stmt.setString(2, name);
		  stmt.setInt(3, age);
		  stmt.setString(4, city);
		  // exceute the query 
		  int rowAffected = stmt.executeUpdate();
		  if(rowAffected == 0) {
			  System.out.println("Data not insert");
		  }
		  else {
			  System.out.println("data inserted succesfully");
		  }
		
		  
		 
		
	
	

}
catch(SQLException e){
	e.printStackTrace();
	
	
}

finally {
	try {
		jdbcUtil.closeConnection(connect, stmt);
	}
	catch(SQLException e) {
		
		e.printStackTrace();
	}
}
		
}
}
