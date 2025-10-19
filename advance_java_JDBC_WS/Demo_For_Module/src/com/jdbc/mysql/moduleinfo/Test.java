package com.jdbc.mysql.moduleinfo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Test {
	public static void main(String[] args) {
		//Step-1 : Load & Register the Driver.
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Class Loaded");
		}
		catch (ClassNotFoundException e) {

			e.printStackTrace();
		}


		String url="jdbc:mysql://localhost:3306/jdbc_studentdb";
		String user="root";
		String password="Suresh@123";
		// Step-2 : Establish the Connecton.
		
			try {
				Connection conn=DriverManager.getConnection(url,user,password);
				System.out.println("Connection Established");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}





	}

}
