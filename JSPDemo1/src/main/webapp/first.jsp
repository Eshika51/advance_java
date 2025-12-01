<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" session="true" import="java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>ToDo List</title>
</head>
<body>
<h1>ToDo List</h1>
<form action="first.jsp" method="post">
<table>
<tr>
<td>Enter items:</td>
<td><input type="text" name="theItem"></td>
</tr>

<tr>
<td colspan="2" style="text-align:center"><input type="submit" value="SUBMIT"></td>
</tr>
</table>
</form>

<br><hr><br>
<%
	List<String> items = (List<String>) session.getAttribute("myToDoList");
	if(items==null){
		items = new ArrayList<String>();
		session.setAttribute("myToDoList", items);
	}
	
	String item = request.getParameter("theItem");
	
	if(item!=null && item!=""){
		items.add(item);
	}
%>
<br>
My ToDo List
<ol>
<%
	for(String s : items){
		out.print("<li>"+s+"</li>");
	}
%>
</ol>
</body>
</html>