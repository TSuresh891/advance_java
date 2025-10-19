package com.jsp.jdbc.employeedb.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeeDAO {
	public static Connection buildConnection() {
		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_employeedb", "root", "Suresh@123");

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return conn;

	}

	public void addEmployee() {
		Connection conn = buildConnection();
		Scanner sc = new Scanner(System.in);
		try {
			PreparedStatement pst = conn.prepareStatement("Insert into employee values(?,?,?,?,?)");
			System.out.println("Enter the Employeeid ");
			pst.setInt(1, sc.nextInt());
			System.out.println("Enter the EmployeeName ");
			pst.setString(2, sc.next());
			System.out.println("Enter the EmployeeEmail ");
			pst.setString(3, sc.next());
			System.out.println("Enter the EmployeeDesc ");
			pst.setString(4, sc.next());
			System.out.println("Enter the EmployeeSalary");
			pst.setInt(5, sc.nextInt());

			int rowsInserted = pst.executeUpdate();

			if (rowsInserted > 0)
				System.out.println("Data inserted ");
			else
				System.out.println("Data not inserted ");

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public void findEmployeeByName() {
		Connection conn = buildConnection();
		Scanner sc = new Scanner(System.in);

		try {
			// PreparedStatement pst=conn.prepareStatement("Select *from employee where
			// employeeName=?");

			PreparedStatement pst = conn.prepareStatement("Select *from employee where employeeName=?");
			System.out.println("Enter the name");
			pst.setString(1, sc.next());

			ResultSet rs = pst.executeQuery();

			System.out.println("employeeId\temployeeName\temployeeEmail\temployeeDesc\temployeeSalary");
			rs.next();
			System.out.print(rs.getInt(1) + "\t\t");
			System.out.print(rs.getString(2) + "\t\t");
			System.out.print(rs.getString(3) + "\t\t");
			System.out.print(rs.getString(4) + "\t\t");
			System.out.print(rs.getInt(5) + "\t\t");

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public void findEmployeeByNameWithSalaryBetween() {
		Connection conn = buildConnection();
		Scanner sc = new Scanner(System.in);

		try {
			PreparedStatement pst = conn
					.prepareStatement("Select * from employee where employeeSalary between ? and ?");
			System.out.println("Enter the salary 1");
			pst.setInt(1, sc.nextInt());
			System.out.println("Enter the salary 2");
			pst.setInt(2, sc.nextInt());

			ResultSet rs = pst.executeQuery();

			System.out.println("employeeId\temployeeName\temployeeEmail\temployeeDesc\temployeeSalary");
			while (rs.next()) {
				System.out.print(rs.getInt(1) + "\t\t");
				System.out.print(rs.getString(2) + "\t\t");
				System.out.print(rs.getString(3) + "\t\t");
				System.out.print(rs.getString(4) + "\t\t");
				System.out.print(rs.getInt(5) + "\t\t");
				System.out.println();
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public void updateEmployeeSalaryByDesc() {
		Connection conn = buildConnection();
		Scanner sc = new Scanner(System.in);

		try {
			PreparedStatement pst = conn.prepareStatement("update employee set employeeSalary="
					+ "case when employeeDesc='Manager' then employeeSalary=employeeSalary+?"
					+ " when employeeDesc='Sales' then employeeSalary=employeeSalary+? "
					+ "when employeeDesc='Clerk' then employeeSalary=employeeSalary+? "
					+ "else employeeSalary=employeeSalary end");

			System.out.println("Enter the amount to add Manager");
			pst.setInt(1, sc.nextInt());
			System.out.println("Enter the amount to add Sales");
			pst.setInt(2, sc.nextInt());
			System.out.println("Enter the amount to add Clerk");
			pst.setInt(3, sc.nextInt());

			int rowsUpdated = pst.executeUpdate();

			if (rowsUpdated > 0)
				System.out.println("Data's Updated");
			else
				System.out.println("Data's not updated");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
