<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="process.jsp" method="post">
<table>
<tr>
<td>Enter FirstName:</td>
<td><input type="text" name="firstName"></td>
</tr>

<tr>
<td>Enter LastName:</td>
<td><input type="text" name="lastName"></td>
</tr>

<tr>
<td>Enter Age:</td>
<td><input type="number" name="age"></td>
</tr>

<tr>
<td colspan="2" style="text-align:center"><input type="submit" value="SUBMIT"></td>
</tr>
</table>
</form>
</body>
</html>