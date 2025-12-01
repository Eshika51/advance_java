<%@page import="org.springframework.ui.Model"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>User Confirmation</title>
</head>
<body>
 <%
 String user = (String)request.getAttribute("user");
 String pswd = (String)request.getAttribute("pswd");
 if(user.equals("admin") && pswd.equals("pswd")){
 %> 
 <h1>Hello ${user}</h1>
<%
 }else{
%>
<h1>Invalid userName or password</h1>
<%
 }
%>
</body>
</html>