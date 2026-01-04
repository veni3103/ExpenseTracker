package info;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import connection.DBConnection;

/**
 * Servlet implementation class signin
 */
@WebServlet("/signin")
public class signin extends HttpServlet {
	private static final long serialVersionUID = 1L;


	public signin() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter res=response.getWriter();
		String name=request.getParameter("name");
		String password=request.getParameter("password");
		Connection con;
		try {
			con=DBConnection.getConnection();
			Statement state=con.createStatement();
			ResultSet rs=state.executeQuery("insert into userinfo(name,password) values (' "+ name +" ','"+ password +"') returning id");
			if(rs.next()) {
				int id=rs.getInt(1);
				//res.print("Hi "+name+" your UserId is : "+id);
			    res.println("<html><body>");  
			    res.print("Hi "+name+" your UserId is : "+id);
				res.println("<script>");
				res.println("setTimeout(function(){ window.location.href='login.jsp'; }, 3000);");
				res.println("</script>");
			    res.println("</body></html>");
			}
			else {
				res.println("Something is wrong try again");
			}
		} catch (Exception  e) {
			e.printStackTrace();
		}

	}

}
