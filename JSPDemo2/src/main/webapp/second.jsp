<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:forward page="first.jsp">
<jsp:param value="India" name="country"/>
<jsp:param value="UP" name="state"/>
</jsp:forward>
</body>
</html>