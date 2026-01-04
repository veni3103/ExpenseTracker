<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="connection.DBConnection,java.sql.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="remove" method="post">
		<%
	Connection con;
	try {
		con = DBConnection.getConnection();
		Statement state = con.createStatement();
		HttpSession sessions = request.getSession(); // do not create new session
		int id = Integer.parseInt((String) sessions.getAttribute("id"));
		int total = 0;
		if (sessions != null && sessions.getAttribute("id") != null) {
			String password = (String) sessions.getAttribute("password");
			ResultSet rs = state.executeQuery("select * from expenses where id=" + id + " order by date ;");
			out.println("<table border='1'>");
			out.println("<tr><th>Select</th><th>Expenses Count</th><th>DATE</th><th>AMOUNT</th><th>CATEGORY</th><th>ABOUT</th></tr>");
			while (rs.next()) {
		int amount = rs.getInt("amount");
		total += amount;
		Date date = rs.getDate("date");
		String category = rs.getString("category");
		String about = rs.getString("about");
		int expensecount = rs.getInt("expensecount");
		out.println("<tr>");
		 out.println("<td><input type='checkbox' name='selectedIds' value='" + expensecount + "'></td>");
		out.println("<td>" + expensecount + "</td>");
		out.println("<td>" + date + "</td>");
		out.println("<td>" + amount + "</td>");
		out.println("<td>" + category + "</td>");
		out.println("<td>" + about + "</td>");
		out.println("</tr>");
			}
			out.println("</table>");
			out.println("Total expenses :" + total);
		} else {
			System.out.println("error");

		}

	} catch (Exception e) {
		System.out.println("hello");

	}
	%>
		<a href="home.jsp">home</a>
		<button type="submit">submit</button>
	</form>

	<br>
	<br>

</body>
</html>