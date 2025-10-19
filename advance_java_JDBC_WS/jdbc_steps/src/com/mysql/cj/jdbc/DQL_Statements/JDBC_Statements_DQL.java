package com.mysql.cj.jdbc.DQL_Statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_Statements_DQL {
	public static void main(String[] args) {
		Connection conn = null;
		try {
			// Driver driver =new com.mysql.cj.jdbc.Driver();
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_studentdb", "root", "Suresh@123");

			Statement st = conn.createStatement();

			// int rowsInserted=st.executeUpdate("INSERT INTO jdbc_studentdb.student
			// VALUES(102,'Suresh','s@gmail.com',90)");

			ResultSet rs = st.executeQuery("Select *from student");

			System.out.println("Studentid\tStudentname\tStudentgmail\tStudentmarks");

			while (rs.next()) {
				System.out.print(rs.getInt(1) + "\t\t");
				System.out.print(rs.getString(2) + "\t\t");
				System.out.print(rs.getString(3) + "\t\t");
				System.out.print(rs.getInt(4) + "\t\t");
				System.out.println();

			}

			conn.close();

		} catch (SQLException e) {
			System.out.println("Handled");

		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

		}
	}

}
