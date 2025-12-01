<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="com.app.model.Employee, com.app.dao.EmployeeDao, java.lang.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit Employee</title>
</head>
<body>

<%
	 
	int id = Integer.parseInt(request.getParameter("id"));
	Employee e = EmployeeDao.getEmployeeById(id);
%>
<h2>Edit Employee</h2>
<br><hr><br>
<form action="updateEmployee.jsp" method="post">
<table>
<tr>
<td><input hidden="hidden" name="id" value="<%=e.getId()%>"></td>
</tr>
<tr>
<td>Enter FirstName:</td>
<td><input type="text" name="fname" value="<%=e.getFname()%>"></td>
</tr>

<tr>
<td>Enter LastName:</td>
<td><input type="text" name="lname" value="<%=e.getLname()%>"></td>
</tr>

<tr>
<td>Enter Email:</td>
<td><input type="email" name="email" value="<%=e.getEmail()%>"></td>
</tr>

<tr>
<td>Enter Password:</td>
<td><input type="password" name="password" value="<%=e.getPassword()%>"></td>
</tr>

<tr>
<td>Select Gender:</td>
<td>
<%
	if(e.getGender().equals("male")){
%>
<input type="radio" name="gender" value="male" CHECKED>Male
<%
	}
	else{
%>
<input type="radio" name="gender" value="male">Male
<%
	}
	if(e.getGender().equals("female")){
%>
<input type="radio" name="gender" value="female" CHECKED>Female
<%
	}
	else{
%>
<input type="radio" name="gender" value="female">Female
<%
	}
%>
</td>
</tr>

<tr>
<td>Select Age-Group: </td>
<td><select name="age">
<option value="select" selected="selected">Select
<%
	if(e.getAge().equals("20-30")){
%>
<option value="20-30" selected="selected">20-30
<%
	}
	else if(e.getAge().equals("31-40")){
%>
<option value="31-40" selected="selected">31-40
<%
	}
	else if(e.getAge().equals("41-50")){
%>
<option value="41-50" selected="selected">41-50
<%
	}
	else if(e.getAge().equals("51-60")){
%>
<option value="51-60" selected="selected">51-60
<%
	}
%>
</select>
</td>
</tr>

<tr>
<td><input type="checkbox" name="check"></td>
<td>Agree Terms and Conditions</td>
</tr>

<tr>
<td colspan="2" style="text-align:center"><input type="submit" value="SUBMIT"></td>
</table>
</form>
</body>
</html>