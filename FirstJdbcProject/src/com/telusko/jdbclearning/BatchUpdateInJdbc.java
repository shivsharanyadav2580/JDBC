package com.telusko.jdbclearning;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class BatchUpdateInJdbc {
	


public static void main(String[] args) {

    Connection connect = null;
    PreparedStatement stmt1 = null;

    try {
    	// getting conection
    	
        connect = jdbcUtil.getConnection();
        // query exceution
        

        String sql = "update studentinfo set age = ? where id = ?";
//        String sql = "delete from studentinfo where id = ? ";
        stmt1 = connect.prepareStatement(sql);
        

        stmt1.setInt(1 ,3);
        stmt1.setInt(2, 4);
        stmt1.addBatch();
        
        stmt1.setInt(1 , 50);
        stmt1.setInt(2, 60);
        stmt1.addBatch();
        
        stmt1.executeBatch();
        System.out.println("check the db ");
        
        
        
        


        int rowAffected = stmt1.executeUpdate();

        if(rowAffected == 0) {
//            System.out.println("No row affected");
        	System.out.println("Not able to delete");
        } else {
            System.out.println("Operation successful");
        }

    } 
    catch(SQLException e) {
        e.printStackTrace();
    }
}
}