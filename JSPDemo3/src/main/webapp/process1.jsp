<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h2>Student Details:-</h2>
<table>
<tr>
<th>FirstName</th>
<th>LastName</th>
<th>Age</th>
<th>Status</th>
</tr>

<tr>
<c:forEach var="temp" items="${list}">
<tr>
<td><c:out value="${temp.fname}"/></td>
<td><c:out value="${temp.lname}"/></td>
<td><c:out value="${temp.age}"/></td>
<c:if test="${temp.age>18}">
<td>Eligible</td>
</c:if>
<c:if test="${not (temp.age>18)}">
<td>--</td>
</c:if>
</tr>
</c:forEach>
</tr>
</table>
</body>
</html>