<%@page import="java.sql.ResultSet"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	ResultSet rs = (ResultSet) request.getAttribute("results");
	%>

	<h2>Products Details Table</h2>
	<table border="1px">
		<tr>
			<td>ProductId</td>
			<td>ProductName</td>
			<td>ProductPrice</td>
			<td>Update</td>
			<td>Delete</td>
		</tr>

		<%
		while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getInt(1)%></td>
			<td><%=rs.getString(2)%></td>
			<td><%=rs.getInt(3)%></td>
			<td><a href="find-all-by-id?productid=<%=rs.getInt(1)%>">UPDATE</a></td>
			<td><a href="delete-all-by-id?productid=<%=rs.getInt(1)%>">DELETE</a></td>


		</tr>
		<%
		}
		%>
	</table>
	<a href="index.jsp">"index.jsp"</a>
</body>
</html>