package com.jsp.jdbc_Prepared_Statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBC_Prepared_Statement_Update {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager
					.getConnection("jdbc:mysql://localhost:3306/jdbc_studentdb?user=root&password=Suresh@123");

			PreparedStatement pst = conn.prepareStatement("Update student set studentmarks=? where studentid=?");
			System.out.println("Enter the marks ");
			pst.setInt(1, scan.nextInt());
			System.out.println("enter the studentid ");
			pst.setInt(2, scan.nextInt());

			int rowsUpdated = pst.executeUpdate();

			if (rowsUpdated > 0) {
				System.out.println(rowsUpdated + " Date Updated");

			} else {
				System.out.println("Date not Updated !!");
			}

		}

		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}
	}

}
