import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
//login code//
public class LoginDemo1 extends HttpServlet
{
	public void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException
	{
		PrintWriter out=response.getWriter();
		
		String s1=request.getParameter("un");
		String s2=request.getParameter("up");
		
		out.println("<html>");
		out.println("<body>");
		try
		{
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  Connection con=DriverManager.getConnection("jdbc:mysql://" + System.getenv("MYSQLHOST") + ":" + System.getenv("MYSQLPORT") + "/" + System.getenv("MYSQLDATABASE") + "?useSSL=false&allowPublicKeyRetrieval=true", System.getenv("MYSQLUSER"), System.getenv("MYSQLPASSWORD"));
		  Statement  st=con.createStatement();
		  ResultSet rs=st.executeQuery("select * from regis where UNAME='"+s1+"' AND UPASS='"+s2+"' ");
		 
                  if(rs.next())
		  {
                      Cookie ck=new Cookie("un",s1);
                      ck.setMaxAge(60*30);
                      response.addCookie(ck);
                      
                      Cookie ck2=new Cookie("up",s2);
                      ck.setMaxAge(60*30);
                      response.addCookie(ck2);
                     
                      
                      HttpSession session=request.getSession();
                      session.setAttribute("un",s1);
                      
                      response.sendRedirect("MenuDemo1");
		  }
		  else
		  {
		        out.println("<h1> Invalid UserName and Password</h1>");
		  }
		  con.close();
		}
		
		catch(Exception e)
		{
		out.println(e);			
		}
		
		out.println("</body>");
		out.println("</html>");
		out.close();
	}
}