import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class LoginServlet3 extends HttpServlet{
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
            pw.println("<title>Login Response</title>");
            pw.println("</head>");
            pw.println("<body>");
            String userid=request.getParameter("uid");
            String password=request.getParameter("pwd");
            try{
                ps.setString(1,userid);
                ps.setString(2,password);
                ResultSet rs=ps.executeQuery();
                if(rs.next()){
                    String username=rs.getString(1);
                    pw.println("<p>Hello "+username+"</p>");
                    pw.println("<p>Welcome to my website!</p>");
                }else{
                    response.sendRedirect("signin.html");
                    //pw.println("<p>Sorry! Invalid userid or password</p>");
                   // pw.println("<p><a href='signin.html'>Try again</a></p>");
                   //  pw.println("<p>New User ?<a href='signup.html'>Sign Up</a></p>");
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