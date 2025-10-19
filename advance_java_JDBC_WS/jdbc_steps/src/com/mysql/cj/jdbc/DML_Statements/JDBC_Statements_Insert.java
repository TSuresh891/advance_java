package com.mysql.cj.jdbc.DML_Statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;
import com.mysql.cj.protocol.Resultset;

public class JDBC_Statements_Insert {
	public static void main(String[] args) {
		
		try {
			// Step-1 : Load & Register the Driver.
			Driver driver = new com.mysql.cj.jdbc.Driver();
			DriverManager.registerDriver(driver);
			// (OR)
			// DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

			// Step-2 : Establish the Connection.
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306", "root", "Suresh@123");

			// Step-3: Create Statement.
			Statement st = conn.createStatement();

			// Step-4 : Execute the Query.
			int rowsInserted = st
					.executeUpdate("INSERT INTO jdbc_studentdb.student VALUES(108,'Mahesh','m@gmail.com',70)");

			// Step-5 : Process the result
			if (rowsInserted > 0) {
				System.out.println(rowsInserted + " Data inserted");
			} else {
				System.out.println("Data not inserted");
			}

			conn.close();

		} catch (SQLException e) {
			//System.out.println("Handled");
			e.printStackTrace();

		}

	}
}
