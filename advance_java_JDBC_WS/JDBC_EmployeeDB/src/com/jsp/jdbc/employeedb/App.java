package com.jsp.jdbc.employeedb;

import com.jsp.jdbc.employeedb.Dao.EmployeeDAO;

public class App {
	public static void main(String[] args) {
		// switch cases
		
		EmployeeDAO e = new EmployeeDAO();
		EmployeeDAO.buildConnection();
		//e.addEmployee();
		//e.findEmployeeByName();
		//e.findEmployeeByNameWithSalaryBetween();
	e.updateEmployeeSalaryByDesc();
		
	}

}
