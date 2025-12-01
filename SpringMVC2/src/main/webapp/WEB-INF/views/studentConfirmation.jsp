<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="com.app.entity.Student"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Confirmation</title>
</head>
<body>
<h1>Student Confirmed!!</h1><br><br>
<strong>FirstName: ${theStudent.firstName}</strong><br><br>
<strong>LastName: ${theStudent.lastName}</strong><br><br>
<strong>Country: ${theStudent.country}</strong><br><br>
<strong>Favorite Language: ${theStudent.favoriteLanguage}</strong><br><br>
<strong>Operating Systems:</strong><br>
<%
	String[] os = request.getParameterValues("operatingSystems");
	System.out.println(os[0]+os[1]);
	pageContext.setAttribute("os", os);
%>
<c:forEach var="temp" items="${os}">
<h3>${temp}</h3>
</c:forEach> 
</body>
</html>