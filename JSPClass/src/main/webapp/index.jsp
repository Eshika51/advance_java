<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core"%>
    <%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>

<c:set var="theLocale" value="${not empty param.theLocale ? param.theLocale : pageContext.request.locale}"/>

<!-- param.theLocale : Read the Locale param sent by the link
pageContext.request.locale : Read the locale sent by browser HTTP request -->
<fmt:setLocale value="${theLocale}"/>
<fmt:setBundle basename="com.app.mylabels"/>
</head>
<body>

<a href="index.jsp?theLocale=en_US">English(US)</a>
|
<a href="index.jsp?theLocale=es_ES">Spanish(ES)</a>
|
<a href="index.jsp?theLocale=de_DE">German(DE)</a>
|
<a href="index.jsp?theLocale=hi_IN">Hindi(IN)</a>

<hr>
<fmt:message key="label.greeting"/><br><br>
<fmt:message key="label.firstname"/><i> Eshika</i><br><br>
<fmt:message key="label.lastname"/><i> Sharma</i><br><br>
<fmt:message key="label.welcome"/><br><br>

<hr>
Selected Locale: ${theLocale}

</body>
</html>