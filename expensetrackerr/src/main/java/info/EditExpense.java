package info;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.Statement;

import connection.DBConnection;

/**
 * Servlet implementation class EditExpense
 */
@WebServlet("/EditExpense")
public class EditExpense extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public EditExpense() {
		super();
		// TODO Auto-generated constructor stub
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String price=request.getParameter("amount");
		int amount;
		if(price==null || price.trim().isEmpty()) {
			amount=0;
		}
		else {
			amount=Integer.parseInt(price);
		}
		String category=request.getParameter("category");
		String date=request.getParameter("date");
		String about=request.getParameter("about");
		PrintWriter res=response.getWriter();
		Connection con;
		HttpSession sessions=request.getSession();
		int id=Integer.parseInt((String)sessions.getAttribute("id"));
		int expensecount=Integer.parseInt((String)sessions.getAttribute("expensecount"));
		System.out.println(category +" : "+date+" : "+about+" : "+amount+"");
		Date sqlDate = null ;
		if(date != null && !date.trim().isEmpty()) {
			sqlDate = Date.valueOf(date);
		}
		try {
			con=DBConnection.getConnection();
			Statement statement=con.createStatement();
			ResultSet rs=statement.executeQuery("select * from expenses where id="+id +" and expensecount="+expensecount);
			if(rs.next()) {

				if(category==null || category.trim().isEmpty()) {
					category=rs.getString("category");
				}
				if(sqlDate==null ) {
					sqlDate=rs.getDate("date");
				}
				if(about==null|| about.trim().isEmpty()) {
					about=rs.getString("about");
				}
				if(amount==0) {
					rs.getInt("amount");
				}
			}
			System.out.println(category +" : "+date+" : "+about+" : "+amount+"");
			int update=statement.executeUpdate("update  expenses set amount="+amount +", category='"+category+"', date='"+sqlDate+"', about='"+about+"' where id="+id +" and expensecount="+expensecount);
			if(update>0) {
			    res.println("<html><body>");  
			    res.print("Hi update is successfully done ");
				res.println("<script>");
				res.println("setTimeout(function(){ window.location.href='home.jsp'; }, 3000);");
				res.println("</script>");
			    res.println("</body></html>");
			}
		}
		catch(Exception e) {

		}
	}

}
