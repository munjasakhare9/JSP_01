package com.demo;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class ThirdServlet extends GenericServlet {

	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {

		System.out.println("This is Third servlet Execute successfully...");

		arg1.setContentType("text/html");
		arg1.getWriter().println("<h1>Third Servlet executed successfully!</h1>");
	}

}
