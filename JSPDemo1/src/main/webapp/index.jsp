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
<td>Enter your name:</td>
<td><input type="text" name="name"></td>
</tr>

<tr>
<td>Select Programming Languages:</td>
<td>
<input type="checkbox" name="lang" value="C">C
<input type="checkbox" name="lang" value="C++">C++
<input type="checkbox" name="lang" value="Java">Java
<input type="checkbox" name="lang" value="Python">Python
<input type="checkbox" name="lang" value="C#">C#
</td>
</tr>

<tr>
<td colspan="2" style="text-align:center"><input type="submit" value="SUBMIT"></td>
</tr>
</table>
</form>
</body>
</html>