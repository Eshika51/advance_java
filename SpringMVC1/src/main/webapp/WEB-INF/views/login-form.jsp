<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login Form</title>
</head>
<body>
<h1>Login</h1>
<form action="process" method="post">
<table>
<tr>
<td>Enter UserName:</td>
<td><input type="text" name="username"></td>
</tr>

<tr>
<td>Enter Password: </td>
<td><input type="password" name="pswd"></td>
</tr>

<tr>
<td colspan="2" style="text-align:center"><input type="submit" value="LOGIN"></td>
</tr>
</table>
</form>
</body>
</html>