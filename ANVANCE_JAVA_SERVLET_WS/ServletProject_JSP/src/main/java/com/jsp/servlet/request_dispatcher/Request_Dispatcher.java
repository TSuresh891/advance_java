package com.jsp.servlet.request_dispatcher;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class Request_Dispatcher extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		int receivedId=Integer.parseInt(req.getParameter("id"));
		String receivedName=req.getParameter("name");
		
		req.setAttribute("key 1", receivedId);
		req.setAttribute("key 2", receivedName);
		RequestDispatcher rd=req.getRequestDispatcher("output.jsp");
		rd.forward(req,res);
		
	}

}
