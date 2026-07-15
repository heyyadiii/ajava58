import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class DeleteDemo1 extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String rno = request.getParameter("un"); // Roll number to delete

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Delete Record</title>");
        out.println("<link rel='stylesheet' type='text/css' href='abc.css'>"); // Navbar CSS
        out.println("</head>");
        out.println("<body>");

        // Navbar
        out.println("<div id='mymenu'>");
        out.println("<ul>");
        out.println("<li><a href='index.jsp'>Home</a></li>");
        out.println("<li><a href='InsertDemo2.html'>Insert</a></li>");
        out.println("<li><a href='SearchDemo.html'>Search</a></li>");
        out.println("<li><a href='ShowAll'>ShowAll</a></li>");
        out.println("<li><a href='UpdateDemo1.html'>Update</a></li>");
        out.println("<li><a href='Deletedemo.html'>Delete</a></li>");
        out.println("<li><a href='login.html'>Logout</a></li>");
        out.println("</ul>");
        out.println("</div>");

        out.println("<div style='text-align:center; margin-top:50px;'>");
        out.println("<h2>Delete Record</h2>");
        out.println("</div>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
           Connection con = DriverManager.getConnection(
        "jdbc:mysql://" + System.getenv("MYSQLHOST") + ":" + System.getenv("MYSQLPORT") + "/" + System.getenv("MYSQLDATABASE") + "?useSSL=false&allowPublicKeyRetrieval=true", System.getenv("MYSQLUSER"), System.getenv("MYSQLPASSWORD"));

            Statement st = con.createStatement();
            int rows = st.executeUpdate("DELETE FROM insmarks WHERE UROLL='" + rno + "'"); // Correct column & variable

            if (rows > 0) {
                out.println("<p style='color:green; text-align:center;'>Record with RNo: " + rno + " deleted successfully.</p>");
            } else {
                out.println("<p style='color:red; text-align:center;'>No record found with RNo: " + rno + "</p>");
            }

            out.println("<p style='text-align:center;'><a href='ShowAll'>View All Records</a></p>");

            con.close();
        } catch (Exception e) {
            out.println("<p style='color:red; text-align:center;'>" + e + "</p>");
        }

        out.println("</body>");
        out.println("</html>");
        out.close();
    }
}
