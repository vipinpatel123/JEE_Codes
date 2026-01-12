import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class UserInputServlet extends HttpServlet{
    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{
        response.setContentType("text/html");
        PrintWriter pw=response.getWriter();
       String name=request.getParameter("name");
       String gender=request.getParameter("gender");
       String []hobbies=request.getParameterValues("hobbies");
        pw.println("<html>");
        pw.println("<head>");
        pw.println("<title>UserInput Servlet</title>");
        pw.println("</head>");
        pw.println("<body>");
        pw.println("<p>Your name is :<strong>"+name+"</strong></p>");
         pw.println("<p>Your gender is :<strong>"+gender+"</strong></p>");
         String str="";
         for(String hobby:hobbies){
              str=str+hobby+",";
         }
         str=str.substring(0,str.length()-1);
         pw.println("<p>Your hobbies are :<strong>"+str+"</strong></p>");
        pw.println("</body>");
        pw.println("</html>");
        pw.close();

    }

}