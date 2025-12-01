package com.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import com.app.controller.dao.StudentDetailsDao;
import com.app.model.StudentDetails;

 
@WebServlet("/stuserv")
public class StudentDisplay extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
     
    public StudentDisplay() {
        super();
        // TODO Auto-generated constructor stub
    }

	 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType("text/html");
		 PrintWriter pw = response.getWriter();
		 
		 StudentDetails sd = new StudentDetails();
		 
		 String prno = request.getParameter("studentPrno");
		 
		 try {
			sd = StudentDetailsDao.fetchDetails(prno);
			pw.write("PRNO: "+sd.getPrno()+"<br>Name: "+sd.getName());
			pw.write("<br><html><body><table><tr>");
			pw.write("<th>Mathematics</th> <th>Chemistry</th> <th>Physics</th> <th>English</th> <th>Computer Science</th></tr>");
			pw.write("<tr><td>"+sd.getMathematics()+"</td><td>"+sd.getChemistry()+"</td><td>"+sd.getPhysics()+"</td><td>"+sd.getEnglish()+
					"<td></td>"+sd.getComputerScience());

		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
	}

	 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
