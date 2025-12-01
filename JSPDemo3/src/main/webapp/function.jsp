<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
    <%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Function</title>
</head>
<body>
<c:set var="num1" value="10"/>
Num1: <c:out value="${num1}"/>

<br>
<c:out value="${10>10 }"/>

<br>
<c:set var="name" value="eshika"/>
<c:out value="${fn:toUpperCase(name)}"/>
</body>
</html>