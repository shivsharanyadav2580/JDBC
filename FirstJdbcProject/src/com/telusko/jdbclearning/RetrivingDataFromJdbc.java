package com.telusko.jdbclearning;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class RetrivingDataFromJdbc {
	

    public static void main(String[] args) {

        Connection connect = null;
        PreparedStatement stmt1 = null;
        ResultSet rs = null;

        try {
        	// getting conection
        	
            connect = jdbcUtil.getConnection();
            // query exceution
            

//            String sql = "update studentinfo set age = ? where id = ?";
            String sql = "select id , sname , age , scity from studentinfo  where id = ? ";
            stmt1 = connect.prepareStatement(sql);

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the id you want to delet");
            Integer id = sc.nextInt();
            stmt1.setInt(1, id);
            
           rs =  stmt1.executeQuery();
           
           
           if(rs.next()) {
        	   Integer sid = rs.getInt(1);
        	   String sname= rs.getString(2);
        	   Integer age = rs.getInt(3);
        	   String city = rs.getString(4);
        	   System.out.println(sid + sname  + age + city);
        	   
        	   
           }
           else {
        	   System.out.println("Not getting data ");
           }
        }

            



        catch(SQLException e) {
            e.printStackTrace();
        }
        
        }
    
    }
        



