<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="java.util.*, com.app.model.Employee, com.app.dao.EmployeeDao"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Employee details</title>
</head>
<body>
<%
	List<Employee> list = EmployeeDao.getAllEmployee();
	pageContext.setAttribute("list", list);
%>

<h1>Employee Details:-</h1>
<hr>
<table border="">
<tr>
<th>ID</th>
<th>FirstName</th>
<th>LastName</th>
<th>Email-Id</th>
<th>Password</th>
<th>Gender</th>
<th>AgeGroup</th>
<th>Edit</th>
<th>Delete</th>
</tr>

<c:forEach var="temp" items="${list}">
<tr>
<td>${temp.id}</td>
<td>${temp.fname}</td>
<td>${temp.lname}</td>
<td>${temp.email}</td>
<td>${temp.password}</td>
<td>${temp.gender}</td>
<td>${temp.age}</td>
<td><a href="editEmployee.jsp?id=${temp.id}">Edit</a></td>
<td><a href="deleteEmployee.jsp?id=${temp.id}">Delete</a></td>
</tr>
</c:forEach>
</table>
</body>
</html>