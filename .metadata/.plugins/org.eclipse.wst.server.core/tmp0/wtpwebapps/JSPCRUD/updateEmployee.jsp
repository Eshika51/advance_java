<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="com.app.dao.EmployeeDao"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Update Employee</title>
</head>
<body>
<jsp:useBean id="e" class="com.app.model.Employee"></jsp:useBean>
<jsp:setProperty property="*" name="e"/>

<%
	boolean status = EmployeeDao.updateEmployee(e);

	if(status)
		response.sendRedirect("viewEmployee.jsp");
%>
</body>
</html>