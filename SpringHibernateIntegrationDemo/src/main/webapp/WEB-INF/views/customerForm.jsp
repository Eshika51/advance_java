<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Customer Form</title>
<style type="text/css">
  .error{color:red;}
</style>
</head>
<body>
<h1>Spring MVC - CRUD Operation</h1>
<br><hr>
<h2>Customer form</h2>
<hr>
<form:form action="saveCustomer" modelAttribute="theCustomer" method="post">
<table>
<tr>
<td><form:hidden path="id"/></td>
</tr>

<tr>
<td>Enter FirstName:</td>
<td><form:input path="firstName"/></td>
</tr>

<tr>
<td>Enter lastName:</td>
<td><form:input path="lastName"/></td>
</tr>

<tr>
<td>Enter Email:</td>
<td>
<form:input path="email"/>
<form:errors path="email" cssClass="error"/>
</td>
</tr>

<tr>
<td colspan="2" style="text-align:center"><form:button name="submit">Submit</form:button>
</tr>
</table>
</form:form>
</body>
</html>