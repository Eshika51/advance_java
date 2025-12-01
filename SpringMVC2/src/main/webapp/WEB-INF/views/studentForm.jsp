<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Form</title>
</head>
<body>
<h1>Student Form</h1>
<form:form action="processForm" modelAttribute="theStudent" method="post">
<table>
<tr>
<td>Enter FirstName:</td>
<td><form:input path="firstName"/></td>
</tr>

<tr>
<td>Enter LastName:</td>
<td><form:input path="lastName"/></td>
</tr>

<tr>
<td>Enter Country:</td>
<td>
<form:select path="country">
<form:options items="${theStudent.countryOptions}"/>
</form:select>
</td>
</tr>

<tr>
<td>Select Favorite Language</td>
<td>
Java<form:radiobutton path="favoriteLanguage" value="Java"/>
Spring<form:radiobutton path="favoriteLanguage" value="Spring"/>
MicroServices<form:radiobutton path="favoriteLanguage" value="MicroServices"/>
</td>
</tr>

<tr>
<td>Choose Operating Systems</td>
<td>
Windows<form:checkbox path="operatingSystems" value="Windows"/>
Mac<form:checkbox path="operatingSystems" value="Mac"/>
Linux<form:checkbox path="operatingSystems" value="Linux"/>
</td>
</tr>

<tr>
<td colspan="2" style="text-align:center"><form:button name="submit">Register</form:button></td>
</tr>
</table>
</form:form>
</body>
</html>