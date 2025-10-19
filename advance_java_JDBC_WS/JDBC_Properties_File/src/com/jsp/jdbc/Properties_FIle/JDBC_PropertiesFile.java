package com.jsp.jdbc.Properties_FIle;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class JDBC_PropertiesFile {
	public static void main(String[] args) {
		Connection conn = null;
		try {
			FileReader fr = new FileReader("DBConnection.Properties");
			Properties p = new Properties();
			p.load(fr);
             String URL=p.getProperty("url");
			conn = DriverManager.getConnection(URL, p);

			PreparedStatement pst = conn.prepareStatement("Select *from student");

			ResultSet rs = pst.executeQuery();
			System.out.println("studentid\tstudentname\tstudentemail\tstudentmarks");
			while (rs.next()) {
				System.out.print(rs.getInt(1)+"\t\t");
				System.out.print(rs.getString(2)+"\t\t");
				System.out.print(rs.getString(3)+"\t\t");
				System.out.print(rs.getInt(4)+"\t\t");
				System.out.println();
			}
		} catch (IOException | SQLException e) {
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
