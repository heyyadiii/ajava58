import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class UpdateDemo1 extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter out = response.getWriter();

        // Parameters from form
        String s1 = request.getParameter("n1"); // RNo
        String s2 = request.getParameter("n2"); // Name
        String s3 = request.getParameter("n3"); // Phy
        String s4 = request.getParameter("n4"); // Chem
        String s5 = request.getParameter("n5"); // Maths

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
           Connection con = DriverManager.getConnection(
        "jdbc:mysql://" + System.getenv("MYSQLHOST") + ":" + System.getenv("MYSQLPORT") + "/" + System.getenv("MYSQLDATABASE") + "?useSSL=false&allowPublicKeyRetrieval=true", System.getenv("MYSQLUSER"), System.getenv("MYSQLPASSWORD"));

            Statement st = con.createStatement();
            int x = st.executeUpdate(
                    "UPDATE insmarks SET UNAME='" + s2 + "', UPHY='" + s3 + "', UCHEM='" + s4 + "', UMATH='" + s5 + "' WHERE UROLL='" + s1 + "'");

            con.close();

            // Redirect to show all page after update
            response.sendRedirect("ShowAll");

        } catch (Exception e) {
            out.println("<html><body>");
            out.println("<p style='color:red; text-align:center;'>" + e + "</p>");
            out.println("</body></html>");
        }
    }
}
