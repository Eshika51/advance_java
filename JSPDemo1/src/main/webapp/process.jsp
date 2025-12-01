<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
Name: ${param.name}
<br><br><br>
Selected Languages:-
<hr>
<ul>
<%
	String str[] = request.getParameterValues("lang");

	for(String s : str){
		out.write("<li>"+s+"</li>");
	}
%>
</ul>
</body>
</html>