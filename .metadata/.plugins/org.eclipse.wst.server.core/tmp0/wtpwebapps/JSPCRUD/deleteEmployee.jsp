<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="com.app.model.Employee, com.app.dao.EmployeeDao"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Delete Employee</title>
</head>
<body>
<%
	int id = Integer.parseInt(request.getParameter("id"));
	Employee e = EmployeeDao.getEmployeeById(id);
	
	int i = EmployeeDao.deleteEmployeeById(e);
	
	if(i == 1){
		
		request.getRequestDispatcher("viewEmployee.jsp").include(request, response);
		out.print("Delete Successfully");
	}
%>
</body>
</html>