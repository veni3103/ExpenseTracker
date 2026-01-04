package info;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class edit
 */
@WebServlet("/edit")
public class edit extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public edit() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String val=request.getParameter("selectedIds");
		HttpSession sessionss=request.getSession();
		int id=Integer.parseInt((String)sessionss.getAttribute("id"));
		//System.out.println("selectid: "+val +"id: "+id);
		sessionss.setAttribute("expensecount", val);
		response.sendRedirect("EditExpense.jsp");
		System.out.println("selectid: "+val +"id: "+id);
	}

}
