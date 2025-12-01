<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="com.app.dao.EmployeeDao"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:useBean id="e" class="com.app.model.Employee"></jsp:useBean>
<jsp:setProperty property="*" name="e"/>

<%
	int i = EmployeeDao.saveEmployee(e);
	if(i == 1){
		out.print("Data is added");
		request.getRequestDispatcher("viewEmployee.jsp").include(request, response);
	}
	else{
		out.write("Error Occurred");
	}
%>
</body>
</html>