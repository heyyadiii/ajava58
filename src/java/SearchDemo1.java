import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class SearchDemo1 extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String s1 = request.getParameter("u1"); // RNo

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Search Student</title>");
        out.println("<link rel='stylesheet' type='text/css' href='abc.css'>"); // CSS properly linked
        out.println("</head>");
        out.println("<body>");

        // Navbar (home page style)
        out.println("<div id='mymenu'>");
        out.println("<ul>");
        out.println("<li><a href='index.jsp'>Home</a></li>");
        out.println("<li><a href='insertdemo.html'>Insert</a></li>");
        out.println("<li><a href='searchdemo.html'>Search</a></li>");
        out.println("<li><a href='ShowAll'>ShowAll</a></li>");
        out.println("<li><a href='updatedemo.html'>Update</a></li>");
        out.println("<li><a href='deletedemo.html'>Delete</a></li>");
        out.println("<li><a href='login.html'>Logout</a></li>");
        out.println("</ul>");
        out.println("</div>");

        out.println("<div style='text-align:center; margin-top:50px;'>");
        out.println("<h2>Search Result</h2>");
        out.println("</div>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
Connection con = DriverManager.getConnection(
        "jdbc:mysql://" + System.getenv("MYSQLHOST") + ":" + System.getenv("MYSQLPORT") + "/" + System.getenv("MYSQLDATABASE") + "?useSSL=false&allowPublicKeyRetrieval=true", System.getenv("MYSQLUSER"), System.getenv("MYSQLPASSWORD"));
            // Use PreparedStatement for safety
            PreparedStatement pst = con.prepareStatement("SELECT * FROM insmarks WHERE UROLL = ?");
            pst.setString(1, s1);
            ResultSet rs = pst.executeQuery();

            out.println("<center>");

            if (rs.next()) {
                out.println("<form action='UpdateDemo1' method='get'>");
                out.println("<table cellpadding='12'>");

                out.println("<tr><td>RNo</td><td><input type='text' name='n1' value='" + rs.getString(1) + "'></td></tr>");
                out.println("<tr><td>Name</td><td><input type='text' name='n2' value='" + rs.getString(2) + "'></td></tr>");
                out.println("<tr><td>Phy</td><td><input type='text' name='n3' value='" + rs.getString(3) + "'></td></tr>");
                out.println("<tr><td>Chem</td><td><input type='text' name='n4' value='" + rs.getString(4) + "'></td></tr>");
                out.println("<tr><td>Maths</td><td><input type='text' name='n5' value='" + rs.getString(5) + "'></td></tr>");

                out.println("<tr><th colspan='2'><input type='submit' class='B' value='Update'></th></tr>");
                out.println("</table>");
                out.println("</form>");
            } else {
                out.println("<p style='color:red;'>INVALID RNO..</p>");
            }

            out.println("</center>");
            con.close();
        } catch (Exception e) {
            out.println("<p style='color:red;'>" + e + "</p>");
        }

        out.println("</body>");
        out.println("</html>");
        out.close();
    }
}
