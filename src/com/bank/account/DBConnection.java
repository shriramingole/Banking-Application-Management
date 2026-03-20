package com.bank.account;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBConnection {

	public static Connection getConnection() {

		String url= "jdbc:mysql://localhost:3306/bankingdbapp";
		String username= "root";
		String password ="root";
		Connection connection = null;
		
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class load succesfully..!!!");
			
			
			//Establish connection
			
			try {
				DriverManager.getConnection(url, username, password);
				
				
				//PreparedStatement ps= connection.prepareStatement("insert into student ('1','student','shriramingole@gmail.com')");	
				
				//int i = ps.executeUpdate();
//				
//				if(i>0) {
//					
//					System.out.println("Success");
//				}else {
//					System.out.println("fail");
//				}
				
				if(connection != null) {
					
					System.out.println("Connection to the database is sucessfully");
					
					
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		} catch (ClassNotFoundException e) {
		
			e.printStackTrace();
			System.out.println("Java connetion is sucssful");
			
		}
		finally {
			
			
			if(connection!= null) {
				
				try {
					connection.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		}
		return connection;
		

	}
}
