import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.Date;
public class MyDateTimeServlet2 extends HttpServlet{
    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{
        response.setContentType("text/html");
        PrintWriter pw=response.getWriter();
        ServletContext ctxt=super.getServletContext();
        Date today=(Date)ctxt.getAttribute("currDate");
        System.out.println("Date received....");
        pw.println("<html>");
        pw.println("<head>");
        pw.println("<title>My DateTime Servlet</title>");
        pw.println("<style>h2{color:blue;}</style>");
        pw.println("</head>");
        pw.println("<body>");
        pw.println("<h2>Current date and time at the server"+today+"</h2>");
        pw.println("</body>");
        pw.println("</html>");
        pw.close();

    }

}