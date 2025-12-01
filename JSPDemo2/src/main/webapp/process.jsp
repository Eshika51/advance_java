<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:useBean id="e" class="com.app.Employee"></jsp:useBean>
<jsp:setProperty property="firstName" name="e"/>
<jsp:setProperty property="lastName" name="e"/>
<jsp:setProperty property="age" name="e"/>

<br>
<h2>Employee Details:-</h2>
<hr>
FirstName: <jsp:getProperty property="firstName" name="e"/><br>
LastName: <jsp:getProperty property="lastName" name="e"/><br>
Age: <jsp:getProperty property="age" name="e"/>
</body>
</html>