<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ page isELIgnored="false" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Customers list</title>
</head>
<body>
<h2>CRM - Customer Relationship Manager</h2>
<hr><br>
<input type="button" value="ADD CUSTOMER" onclick="window.location.href='showForm'; return false;"/>

<br><br>
<table>
<tr>
<th>FirstName</th>
<th>LastName</th>
<th>EmailId</th>
<th>Update</th>
<th>Delete</th>
</tr>

<tr>
<c:forEach var="temp" items="${listCust}">
<c:url var="updateLink" value="/customer/showFormForUpdate">
<c:param name="customerId" value="${temp.id}"/>
</c:url>

<c:url var="deleteLink" value="/customer/delete">
<c:param name="customerId" value="${temp.id}"></c:param>
</c:url>

<tr>
<td>${temp.firstName}</td>
<td>${temp.lastName}</td>
<td>${temp.email}</td>
<td><a href="${updateLink}">Update</a></td>
<td><a href="${deleteLink}">Delete</a></td>
</tr>
</c:forEach>
</tr>
</table>
</body>
</html>