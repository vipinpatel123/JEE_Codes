import jakarta.servlet.*;
import java.io.*;
public class MyFirstServlet extends GenericServlet{
    public void service(ServletRequest request,ServletResponse response)throws ServletException,IOException{
        response.setContentType("text/html");
        PrintWriter pw=response.getWriter();
        pw.println("<html>");
        pw.println("<head>");
        pw.println("<title>My First Servlet</title>");
        pw.println("<style>h2{color:red;}</style>");
        pw.println("</head>");
        pw.println("<body>");
        pw.println("<h2>Welcome To The World Of Java Backend!</h2>");
        pw.println("</body>");
        pw.println("</html>");
        pw.close();

    }

}