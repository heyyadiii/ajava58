import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class ShowAll extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        String s1 = (session != null) ? (String) session.getAttribute("un") : null;

        if (s1 == null) {
            response.sendRedirect("login.html");
            return;
        }

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Show All Marks</title>");
        out.println("<link rel='stylesheet' type='text/css' href='abc.css'>"); // CSS properly linked
        out.println("</head>");
        out.println("<body>");

        // Navbar (same as home page)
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

        out.println("<div style='text-align:center; margin-top:50px;'>");
        out.println("<h2>All Table Data</h2>");
        out.println("</div>");

        // Table display
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://" + System.getenv("MYSQLHOST") + ":" + System.getenv("MYSQLPORT") + "/" + System.getenv("MYSQLDATABASE") + "?useSSL=false&allowPublicKeyRetrieval=true", System.getenv("MYSQLUSER"), System.getenv("MYSQLPASSWORD"));            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM insmarks");

            out.println("<center>");
            out.println("<table cellpadding='12'>");
            out.println("<tr>");
            out.println("<th>RNo</th>");
            out.println("<th>Name</th>");
            out.println("<th>Phy</th>");
            out.println("<th>Chem</th>");
            out.println("<th>Maths</th>");
            out.println("</tr>");

            while(rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString(1) + "</td>");
                out.println("<td>" + rs.getString(2) + "</td>");
                out.println("<td>" + rs.getString(3) + "</td>");
                out.println("<td>" + rs.getString(4) + "</td>");
                out.println("<td>" + rs.getString(5) + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("</center>");

            con.close();
        } catch(Exception e) {
            out.println("<p style='color:red; text-align:center;'>" + e + "</p>");
        }

        out.println("</body>");
        out.println("</html>");
        out.close();
    }
}
