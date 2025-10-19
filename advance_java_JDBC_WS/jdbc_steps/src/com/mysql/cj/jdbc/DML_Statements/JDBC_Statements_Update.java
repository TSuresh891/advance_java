package com.mysql.cj.jdbc.DML_Statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class JDBC_Statements_Update {
	public static void main(String[] args) {
		// Step-1 : Load & Register the Driver.
		try {
			// Step-1 : Load & Register the Driver.
			Driver driver = new com.mysql.cj.jdbc.Driver();
			DriverManager.registerDriver(driver);

			// Step-2 : Establish the Connection.
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306", "root", "Suresh@123");

			// Step-3 : Create Statement.
			Statement st = conn.createStatement();

			// Step-4 : Execute the Query.
			int rowUpdated = st
					.executeUpdate("update jdbc_studentdb.student set studentname='Vinod' where studentid=104");

			// Step-5 : Process the result.
			if (rowUpdated != 0)
				System.out.println("Data Updated");
			else
				System.out.println("Data not Updated!!");

		}

		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
