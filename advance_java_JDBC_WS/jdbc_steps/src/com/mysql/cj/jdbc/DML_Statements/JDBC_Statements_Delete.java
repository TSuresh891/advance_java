package com.mysql.cj.jdbc.DML_Statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class JDBC_Statements_Delete {
	public static void main(String[] args) {
		
		try {
			// Step-1 : Load & Register the Driver.
			Driver driver = new com.mysql.cj.jdbc.Driver();
			DriverManager.registerDriver(driver);

			// Step-2 : Establish the Connection.
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306", "root", "Suresh@123");

			// Step-3 : Create Statement.
			Statement st = conn.createStatement();

			// Step-4 : Execute the Statement.
			int rowDeleted = st.executeUpdate("delete from jdbc_studentdb.student where studentname='Mahesh'");

			// Step-5 : Process the results.
			if (rowDeleted > 0)
				System.out.println("Data Deleted");
			else
				System.out.println("Data not Deleted");

			conn.close();
		}

		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
