import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class RegistrationServlet3 extends HttpServlet{
    private Connection conn = null;
    private PreparedStatement ps=null;
    public void init()throws ServletException{
        ServletContext ctxt=super.getServletContext();
        ServletConfig cfg=super.getServletConfig();
        String dbUrl=ctxt.getInitParameter("dburl");
        String username=ctxt.getInitParameter("username");
        String password=ctxt.getInitParameter("password");
        String qry=cfg.getInitParameter("qry");
		try {
			conn = DriverManager.getConnection(dbUrl,username,password);
			System.out.println("Connection done");
			ps = conn.prepareStatement(qry);
        }catch (SQLException ex) {
			System.out.println("Exception:" + ex.getMessage());
            ServletException obj=new ServletException(ex.getMessage());
            throw obj;
		}
    }
    protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{
            
            response.setContentType("text/html");
            PrintWriter pw=response.getWriter();
            pw.println("<html>");
            pw.println("<head>");
            pw.println("<title>Registration Response</title>");
            pw.println("</head>");
            pw.println("<body>");
            String userid=request.getParameter("uid");
            String password=request.getParameter("pwd");
            String username=request.getParameter("uname");
            try{
                ps.setString(1,userid);
                ps.setString(2,password);
                ps.setString(3,username);
                int result=ps.executeUpdate();
                if(result==1){
                    pw.println("<p>Thank you "+username+" for registering with us</p>");
                    pw.println("<p>You can now <a href='signin.html'>Sign In</a></p>");
                }else{
                    pw.println("<p>Sorry! Problem with registration</p>");
                    pw.println("<p><a href='signup.html'>Try again</a></p>");
                    
                }
            }catch (SQLException ex) {
			        System.out.println("Exception:" + ex.getMessage());
                     pw.println("<p>Server is having some issue!</p>");
            
		    }
            finally{
                pw.println("</body>");
                pw.println("</html>");
            }
    }
    public void destroy(){
       try{
            conn.close();
       }catch (SQLException ex) {
			System.out.println("Exception while closing the conn:" + ex.getMessage());
            
		}
    }
}