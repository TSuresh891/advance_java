package com.jsp.hibernate.HibernateProject_EmployeeDB;

import com.jsp.hibernate_employee_dao.EmployeeDao;
import com.jsp.hibernate_employee_entity.Employee;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       EmployeeDao emp=new EmployeeDao();
      // emp.addEmployee();
      // emp.findEmployeeById();
      //emp.updateEmployeeDescAndSalaryById();
      emp.deleteEmployeeId();
    }
}
