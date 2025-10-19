package com.jsp.hibernate.Hibernate_ManyToOne_OneToMany;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Company company=new Company();
        company.setCompanyId(1);
        company.setCompanyName("Google");
        
        Employee emp1=new Employee();
        emp1.setEmployeeId(101);
        emp1.setEmployeeName("Viond");
        emp1.setSalary(45000);
        
        Employee emp2=new Employee();
        emp2.setEmployeeId(102);
        emp2.setEmployeeName("Subbu");
        emp2.setSalary(65000);
        
//        List<Employee> elist=new ArrayList<Employee>();
//        elist.add(emp1);
//        elist.add(emp2);
//        
//        company.setEmployee(elist);
        
        emp1.setCompany(company);
        emp2.setCompany(company);
        
        Configuration cf=new Configuration().configure().addAnnotatedClass(Company.class).addAnnotatedClass(Employee.class);
        SessionFactory sf=cf.buildSessionFactory();
        Session session=sf.openSession();
        Transaction trans=session.beginTransaction();
        
        session.save(company);
        session.save(emp1);
        session.save(emp2);
        
        trans.commit();
        session.close();
        sf.close();
        
        
        
    }
}
