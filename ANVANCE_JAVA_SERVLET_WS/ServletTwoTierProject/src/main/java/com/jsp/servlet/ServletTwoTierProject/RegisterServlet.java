package com.jsp.servlet.ServletTwoTierProject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class RegisterServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		System.out.println("servlet is executing");
		res.setContentType("text/html");
		PrintWriter out=res.getWriter();
		
		
		String s1=req.getParameter("id");
		int sId=Integer.parseInt(s1);
		String sName=req.getParameter("name");
		String eMail=req.getParameter("email");
		String sCourse=req.getParameter("course");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver"); 
			System.out.println("connection done");
			String user="root";
			String password="Suresh@123";
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/student_db",user,password);
            
			String query="insert into students (id,name,email,course) values(?,?,?,?)";
			PreparedStatement pst=conn.prepareStatement(query);
			pst.setInt(1, sId);
			pst.setString(2, sName);
			pst.setString(3, eMail);
			pst.setString(4, sCourse);
			int results=pst.executeUpdate();

			if(results>0) {
				System.out.println("Student details is register");
			}
			else
				System.out.println("Student details is not register");

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

	}


}
