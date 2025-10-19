package com.jsp.servlet_employeedb;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class UpdateEmployee extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		int employeeSalary=Integer.parseInt(req.getParameter("employeeSalary"));
		String employeeName=req.getParameter("employeeName");
		Connection conn=null;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/servlet_employeedb?user=root&password=Suresh@123");
			PreparedStatement pst=conn.prepareStatement("update employee set employeesalary=? where employeename=? ");
			pst.setInt(1, employeeSalary);
			pst.setString(2,employeeName);

			int rowUpdated=pst.executeUpdate();

			PrintWriter pw=res.getWriter();
			if(rowUpdated>0)
				pw.print("<h1>"+rowUpdated+"data updated!!<h1>");
			else
				pw.print("<h1>"+rowUpdated+"data not updated!!<h1>");
		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
		}finally {
			if(conn!=null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}

		}

	}
}
