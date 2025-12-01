<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Details</title>
</head>
<body>
<h2>Student Details:-</h2>
<table>
<tr>
<th>FirstName</th>
<th>LastName</th>
<th>Age</th>
</tr>

<tr>
<c:forEach var="temp" items="${list}">
<tr>
<td>${temp.fname}</td>
<td>${temp.lname}</td>
<td>${temp.age}</td>
</tr>
</c:forEach>
</tr>
</table>
</body>
</html>