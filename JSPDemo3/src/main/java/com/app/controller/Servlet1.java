package com.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.app.model.Student;
import com.app.utility.StudentUtility;

@WebServlet("/servl") 
public class Servlet1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
     
    public Servlet1() {
        super();
        // TODO Auto-generated constructor stub
    }

	 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 List<Student> l = StudentUtility.getStudentList();
		 request.setAttribute("list", l);
		 request.getRequestDispatcher("process1.jsp").forward(request, response);
	}

	 	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
