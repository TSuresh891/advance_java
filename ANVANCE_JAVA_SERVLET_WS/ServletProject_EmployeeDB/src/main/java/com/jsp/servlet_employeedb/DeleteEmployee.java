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

public class DeleteEmployee extends GenericServlet {
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		String employeeName=req.getParameter("employeeName");
		Connection conn=null;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/servlet_employeedb?user=root&password=Suresh@123");
			PreparedStatement pst=conn.prepareStatement("delete table employee where employeename=? ");
			pst.setString(1,employeeName);

			int rowdeleted=pst.executeUpdate();

			PrintWriter pw=res.getWriter();
			if(rowdeleted>0)
				pw.print("<h1>"+rowdeleted+"data updated!!<h1>");
			else
				pw.print("<h1>"+rowdeleted+"data not updated!!<h1>");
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
