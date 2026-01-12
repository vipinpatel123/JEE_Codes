import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class AddNosServlet extends HttpServlet{
    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{
        response.setContentType("text/html");
        PrintWriter pw=response.getWriter();
       pw.println("<html>");
        pw.println("<head>");
        pw.println("<title>AddNosServlet</title>");
        pw.println("</head>");
        pw.println("<body>");
       String num1=request.getParameter("num1");
        String num2=request.getParameter("num2");
       try{
           int a=Integer.parseInt(num1);
           int b=Integer.parseInt(num2);
        pw.println("<p>Nos are "+a+","+b+"</p>");
        pw.println("<p>Their sum is "+(a + b)+"</p>");
       }catch(NumberFormatException ex){
        pw.println("<p>Please input nos only</p>");
       }finally{
     pw.println("</body>");
        pw.println("</html>");
        pw.close();

       }
      }

}