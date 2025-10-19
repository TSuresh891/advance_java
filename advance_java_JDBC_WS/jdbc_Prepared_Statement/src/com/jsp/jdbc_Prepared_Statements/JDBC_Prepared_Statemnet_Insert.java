package com.jsp.jdbc_Prepared_Statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBC_Prepared_Statemnet_Insert {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		Connection conn=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn=DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/jdbc_studentdb?user=root&password=Suresh@123");
			
			PreparedStatement pst=conn.prepareStatement("Insert into student values(?,?,?,?)");
			System.out.println("Enter the Studentid ");
			pst.setInt(1,scan.nextInt());
			System.out.println("Enter the StudentName ");
			pst.setString(2,scan.next());
			System.out.println("Enter the StudentEmail ");
			pst.setString(3,scan.next());
			System.out.println("Enter the StudentMarks ");
			pst.setInt(4,scan.nextInt());
			
			int rowsInserted =pst.executeUpdate();
			
			if(rowsInserted>0) {
				System.out.println(rowsInserted+" Date inserted");
				
			}else {
				System.out.println("Date not inserted !!");
			}
			
		} 
		
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		finally {
			if(conn!=null)
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}
	}

}
