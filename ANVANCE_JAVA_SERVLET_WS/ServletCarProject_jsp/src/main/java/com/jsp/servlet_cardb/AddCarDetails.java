package com.jsp.servlet_cardb;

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
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/add-car-details")
public class AddCarDetails extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("start");
		int carId = Integer.parseInt(req.getParameter("CarId"));
		String carModel = req.getParameter("CarModel");
		String carBrand = req.getParameter("CarBrand");
		String carColour = req.getParameter("CarColour");
		int carPrice = Integer.parseInt(req.getParameter("CarPrice"));

		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager
					.getConnection("jdbc:mysql://localhost:3306/servlet_cardb?user=root&password=Suresh@123");
			PreparedStatement pst = conn.prepareStatement("insert into car values(?,?,?,?,?)");
			pst.setInt(1, carId);
			pst.setString(2, carModel);
			pst.setString(3, carBrand);
			pst.setString(4, carColour);
			pst.setInt(5, carPrice);

			pst.executeUpdate();

			resp.sendRedirect("index.jsp");

		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

	}

}
