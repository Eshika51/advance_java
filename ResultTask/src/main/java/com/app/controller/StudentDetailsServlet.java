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

@WebServlet("/studetails")
public class StudentDetailsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
     
    public StudentDetailsServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType("text/html");
		 PrintWriter pw = response.getWriter();
		 
		 String prno = request.getParameter("stuPrno");
		 String name = request.getParameter("stuName");
		 Integer maths = Integer.parseInt(request.getParameter("mathsMarks"));
		 Integer chem = Integer.parseInt(request.getParameter("chemMarks"));
		 Integer phys = Integer.parseInt(request.getParameter("phyMarks"));
		 Integer eng = Integer.parseInt(request.getParameter("engMarks"));
		 Integer cs = Integer.parseInt(request.getParameter("csMarks"));
		 
		 StudentDetails sd = new StudentDetails();
		 sd.setPrno(prno);
		 sd.setName(name);
		 sd.setMathematics(maths);
		 sd.setChemistry(chem);
		 sd.setPhysics(phys);
		 sd.setEnglish(eng);
		 sd.setComputerScience(cs);
		 
		 try {
			int i = StudentDetailsDao.saveDeatails(sd);
			
			if(i==1) {
				request.getRequestDispatcher("studentdetails.html").include(request, response);
				pw.write("Data is entered");
			}
			else {
				request.getRequestDispatcher("studentdetails.html").include(request, response);
                pw.write("Failed for some reasons");
			}
		} catch (ClassNotFoundException | SQLException e) {
 			e.printStackTrace();
		}
	}

	 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
