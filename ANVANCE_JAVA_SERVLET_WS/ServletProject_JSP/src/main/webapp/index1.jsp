<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<!-- Directive tag -->
<%@ include file="hello.jsp"  %>

	<!-- -Declarative tag -->
	<%!int a = 20;
	String name = "Suresh";
	String[] names = { "Suresh", "Rajesh", "Mahesh" };%>

	<!-- Expression tag -->
	<h2><%=a%></h2>
	<h2><%=name%></h2>

	<!-- Scriptlet tag -->
	<%for(String n:names){ %>
	<h3><%=n%></h3>
	<%}%>
</body>
</html>