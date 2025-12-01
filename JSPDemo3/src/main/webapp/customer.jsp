<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="java.util.*, com.app.model.Customer"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
    
<%
	List<Customer> list = new ArrayList<Customer>();
	list.add(new Customer("Eshika", "Sharma", true));
	list.add(new Customer("Ayush", "Sharma", true));
	list.add(new Customer("Alice", "kim", false));
	list.add(new Customer("Alex", "kim", false));
	list.add(new Customer("Jennie", "Kim", true));
	
	pageContext.setAttribute("list", list);
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Customer Details</title>
</head>
<body>
<h2>Customer Details:-</h2>
<table>
<tr>
<th>FirstName</th>
<th>LastName</th>
<th>Status</th>
</tr>

<c:forEach var="temp" items="${list}">
<tr>
<td>FirstName:<c:out value="${temp.fname}"/></td>
<td>LastName:<c:out value="${temp.lname}"/></td>
<c:choose>
<c:when test="${temp.status}">
<td>Active</td>
</c:when>
<c:otherwise>
<td>Inactive</td>
</c:otherwise>
</c:choose>
</tr>
</c:forEach>
</table>
</body>
</html>