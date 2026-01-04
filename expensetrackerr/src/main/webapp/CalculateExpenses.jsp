
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="connection.DBConnection,java.sql.*,java.io.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
Connection con;
try{
con=DBConnection.getConnection() ;
 Statement state=con.createStatement();
 HttpSession sessions=request.getSession();
 PrintWriter res=response.getWriter();
 if(sessions != null){
		 int id=Integer.parseInt((String)sessions.getAttribute("id"));
	 String password=(String)sessions.getAttribute("password");
	 String []arr={"food","travel","shopping","bills","health","education","entertainment","others"};
	 out.println("<table border='1'>");
	 out.println("<tr><th>CATEGORY</th><th>AMOUNT</th></tr>");
	 int total=0;
	 for(String category:arr){
		 int amount=0;
 ResultSet rs=state.executeQuery("select * from expenses where id="+id +" and category= '"+category+"'");
  while(rs.next()){
	    amount+=rs.getInt("amount");
	 }
  total+=amount;
  out.println("<tr>");
  out.println("<td>" + category + "</td>");
  out.println("<td>" +amount + "</td>");
  out.println("</tr>");
   }
	 out.println("</table>");
	 out.println("Total expenses: "+total);
 }
 else{
	  res.println("<html><body>");  
	    res.print("Please login");
		res.println("<script>");
		res.println("setTimeout(function(){ window.location.href='login.jsp'; }, 3000);");
		res.println("</script>");
	    res.println("</body></html>");
	 
 }
}
catch(Exception e){
	

}
%>

</body>
</html>