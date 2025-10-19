package com.jsp.servlet_cardb;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/save-update")
public class SaveUpdateCarServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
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
			PreparedStatement pst = conn.prepareStatement("Update car set CarModel=?,CarBrand=?,CarColour=?,CarPrice=? where CarId=?");
			pst.setString(1, carModel);
			pst.setString(2, carBrand);
			pst.setString(3, carColour);
			pst.setInt(4, carPrice);
			pst.setInt(5, carId);

			pst.executeUpdate();

			resp.sendRedirect("display-all-car");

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
