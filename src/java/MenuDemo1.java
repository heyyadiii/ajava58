import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class MenuDemo1 extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();
        String s1 = (String) session.getAttribute("un");

        if (s1 != null) {
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Student Menu</title>");
            out.println("<link rel='stylesheet' type='text/css' href='abc.css'>"); // tumhari css file
            out.println("</head>");
            out.println("<body>");

            // Top Menu
            out.println("<div id='mymenu'>");
            out.println("<ul>");
            out.println("<li><a href='index.jsp'>Home</a></li>");
            
            
            out.println("<li><a href='InsertDemo.html'>Insert</a></li>");
            out.println("<li><a href='SearchDemo.html'>Search</a></li>");
            out.println("<li><a href='ShowAll'>ShowAll</a></li>");
            out.println("<li><a href='update.html'>Update</a></li>");
            out.println("<li><a href='DeleteDemo.html'>Delete</a></li>");
            out.println("<li><a href='LogoutDemo1'>Logout</a></li>");
            out.println("</ul>");
            out.println("</div>");

            // Welcome Message
            out.println("<div style='text-align:center; margin-top:50px;'>");
            out.println("<h2> Welcome To Student Management System" + s1 + "</h2>");
            out.println("</div>");

            out.println("</body>");
            out.println("</html>");
            out.close();
        } else {
            response.sendRedirect("login.html");
        }
    }
}
