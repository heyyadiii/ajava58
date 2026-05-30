import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LogoutDemo1 extends HttpServlet
{
	public void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException
	{
            
		Cookie ck=new Cookie("un","");
                ck.setMaxAge(0);
                response.addCookie(ck);
		
            HttpSession session=request.getSession();
                      session.invalidate();
                response.sendRedirect("login.html");
                
	}
}
