package Sessions;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/get")
public class GetSessions extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession hs = request.getSession(false);
		String s1 = (String)hs.getAttribute("book1");
		String s2 = (String)hs.getAttribute("book2");
		String s3 = (String)hs.getAttribute("book3");
		PrintWriter pw = response.getWriter();
		pw.println("<html><body bgcolor=yellow text=green ><center>");
		pw.println("<h1><u>Selected Books</u></h1>");
		if(s1 != null)
		{
			pw.println(s1+"<br>");
		}
		if(s2 != null)
		{
			pw.println(s2+"<br>");
		}
		if(s3 != null)
		{
			pw.println(s3+"<br>");
		}
		pw.println("</center></body></html>");
	}

}
