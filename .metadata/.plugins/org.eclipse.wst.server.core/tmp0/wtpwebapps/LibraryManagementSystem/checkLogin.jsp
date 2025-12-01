 <%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="com.app.model.Student, com.app.dao.DBConnection"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login Check</title>
</head>
<body>
<%
	String role = request.getParameter("role");
	System.out.println(role);
 	System.out.println("CheckRole: "+role);
	
	String username = request.getParameter("username");
	String password = request.getParameter("password");
	System.out.println(username+" "+password);
	
	Student user = DBConnection.getUserByEmail(username);
 
	if(user == null){
		out.print("Invalid username or password");
		request.getRequestDispatcher("login.jsp?role="+role).include(request, response);
	}
	else{
		if(username.equals(user.getEmail()) && password.equals(user.getPassword())){
			request.getRequestDispatcher("bookView.jsp?role="+role).forward(request, response);
		}
		else if(username.equals(user.getEmail()) && password.equals(user.getPassword())){
			request.getRequestDispatcher("bookView.jsp?role="+role).forward(request, response);
		}
		else{
			out.print("Invalid username or password");
			request.getRequestDispatcher("login.jsp?role="+role).include(request, response);
		}
 	}
%>

</body>
</html>