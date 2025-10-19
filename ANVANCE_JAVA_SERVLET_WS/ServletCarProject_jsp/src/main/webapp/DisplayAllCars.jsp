<%@page import="java.sql.ResultSet"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>s
<body>
	<% ResultSet rs=(ResultSet) request.getAttribute("results"); %>
	<table border="1px">
		<tr>
			<td>CarId</td>
			<td>CarModel</td>
			<td>CarBrand</td>
			<td>CarColour</td>
			<td>CarPrice</td>
			<td>Update</td>
			<td>Delete</td>
		</tr>
   	<%
        while (rs.next()){
       
	%>
	<tr>
	<td><%=rs.getInt(1) %></td>
	<td><%=rs.getString(2) %></td>
	<td><%=rs.getString(3) %></td>
	<td><%=rs.getString(4) %></td>
	<td><%=rs.getInt(5) %></td>
	<td><a href="find-all-by-id?carId=<%=rs.getInt(1)%>">UPDATE</a></td>
	<td><a href="delete-all-by-id?carId=<%=rs.getInt(1)%>">DELETE</a></td>
	</tr>
	<%}
   	%>
   	</table>
   	<a href="index.jsp">"index.jsp"</a>
</body>
</html>