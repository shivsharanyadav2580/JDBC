package com.telusko.jdbclearning;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateUsingPrepareStatement {

    public static void main(String[] args) {

        Connection connect = null;
        PreparedStatement stmt1 = null;

        try {
        	// getting conection
        	
            connect = jdbcUtil.getConnection();
            // query exceution
            

//            String sql = "update studentinfo set age = ? where id = ?";
            String sql = "delete from studentinfo where id = ? ";
            stmt1 = connect.prepareStatement(sql);

            Scanner sc = new Scanner(System.in);

            System.out.println("Please enter the ID you want to update:");
            Integer  id = sc.nextInt();
            stmt1.setInt(1, id);
            

//            System.out.println("Enter new age:");
//            int age = sc.nextInt();

//            stmt1.setInt(1, age);
//            stmt1.setInt(2, id);

            int rowAffected = stmt1.executeUpdate();

            if(rowAffected == 0) {
//                System.out.println("No row affected");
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