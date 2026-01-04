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
import java.sql.SQLException;
import java.sql.Statement;

import connection.DBConnection;

/**
 * Servlet implementation class Addexpenses
 */
@WebServlet("/Addexpenses")
public class Addexpenses extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public Addexpenses() {
		super();
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int amount=Integer.parseInt(request.getParameter("amount"));
		String category=request.getParameter("category");
		String date=request.getParameter("date");
		String about=request.getParameter("about");
		PrintWriter res=response.getWriter();
		Connection con;
		HttpSession sessions=request.getSession();
		int id=Integer.parseInt((String)sessions.getAttribute("id"));
		//String password=(String)sessions.getAttribute("password");
		//System.out.println("id in add"+id);
		Date sqlDate = Date.valueOf(date);
		try {
			con=DBConnection.getConnection();
			Statement statement=con.createStatement();
			int rs=statement.executeUpdate("insert into expenses(id,amount,category,date,about) values ("+id+","+ amount+",'"+category+"','"+sqlDate+"','"+about +"');");
			if(rs>0) {

				res.println("<html><body>");  
				res.println("Update successful");
				res.println("<script>");
				res.println("setTimeout(function(){ window.location.href='home.jsp'; }, 2000);");
				res.println("</script>");
				res.println("</body></html>");

			}
			else {
				res.println("something is wrong");
				response.sendRedirect("home.html");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


	}

}
