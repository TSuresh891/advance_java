package com.jsp.jdbc.studentdb.second_way;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_statement_Excecute {
	public static void main(String[] args) {
		Connection conn=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn=DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/jdbc_studentdb?user=root&password=Suresh@123");
			
			Statement st=conn.createStatement();
			
			boolean result=st.execute(
					"update student set studentmarks=100 where studentid=101");
			System.out.println(result);
			
			if(result==false) {
				System.out.println("Date Updated");
			}else {
				System.out.println("Date not updated");
			}
		}
		
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		finally {
			if(conn!=null) {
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
