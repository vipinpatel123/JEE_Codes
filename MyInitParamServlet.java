import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class MyInitParamServlet extends HttpServlet{
     
    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{
            
            response.setContentType("text/html");
            PrintWriter pw=response.getWriter();
            pw.println("<html>");
            pw.println("<head>");
            pw.println("<title>InitPAram Demp</title>");
            pw.println("</head>");
            pw.println("<body>");
            ServletConfig cfg=super.getServletConfig();
            String email=cfg.getInitParameter("emailid");
            String phoneno=cfg.getInitParameter("phoneno");
            pw.println("<p>You can call us at "+phoneno+"</p>");
            pw.println("<p>You can mail us at "+email+"</p>");
            pw.println("</body>");
            pw.println("</html>");
            }
    
    
}