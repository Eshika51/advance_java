package com.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
 
@WebServlet("/teachserv")
public class TeacherLoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    public TeacherLoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter pw = response.getWriter();
		
		String uname = request.getParameter("userName");
		String pswd = request.getParameter("userPassword");
		
		if(uname.equals("admin") && pswd.equals("admin123")) {
			response.sendRedirect("studentdetails.html");
		}
		else {
			request.getRequestDispatcher("teacher.html").include(request, response);
			pw.write("Invalid UserName or Password");
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
