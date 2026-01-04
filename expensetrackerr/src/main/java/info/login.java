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
import java.sql.SQLException;
import java.sql.Statement;

import connection.DBConnection;


@WebServlet("/login")
public class login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public login() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userid=(request.getParameter("userid"));
		int num=0;
		if(userid != null) {
			num=Integer.parseInt(userid);
		}
		String password=request.getParameter("password");
		String id=request.getParameter("userid");
		//doGet(request, response);
		HttpSession session = request.getSession();
		session.setAttribute("password", password);
		session.setAttribute("id", id);
		PrintWriter res=response.getWriter();
		Connection con;
		try {
			con=DBConnection.getConnection();
			Statement state=con.createStatement();
			ResultSet rs=state.executeQuery("Select * from userInfo where id = "+ num  +" and password= '"+password+"'");
			if(rs.next()) {
				response.sendRedirect("home.jsp");
			}
			else {
				res.println("Wrong user id or password");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
