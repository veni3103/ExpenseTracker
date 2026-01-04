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
import java.sql.ResultSet;
import java.sql.Statement;

import connection.DBConnection;
import dbconnection.DBconnection;

/**
 * Servlet implementation class remove
 */
@WebServlet("/remove")
public class remove extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public remove() {
		super();
		// TODO Auto-generated constructor stub
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String [] values=request.getParameterValues("selectedIds");
		HttpSession session=request.getSession();
		int id=Integer.parseInt((String)session.getAttribute("id"));
		Connection con;
		try {
			con = DBConnection.getConnection();
			Statement state=con.createStatement();
			PrintWriter res=response.getWriter();
			//HttpSession session=request.getSession();
			//int id=Integer.parseInt((String)session.getAttribute("userid"));
			for(String str:values) {
				int val=Integer.parseInt(str);
				System.out.println("expensecout: "+val +"   id: "+id);
				int rs=state.executeUpdate("delete from expenses where id= "+id + " and expensecount="+val+";");
				if(rs>0) {
					res.println("<html><body>");  
					res.println("data removed successful");
					res.println("<script>");
					res.println("setTimeout(function(){ window.location.href='home.jsp'; }, 2000);");
					res.println("</script>");
					res.println("</body></html>");

				}
			}
		}
		catch(Exception e) {
			System.out.println();
			e.printStackTrace();

		}

	}
}
