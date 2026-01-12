import java.util.Date;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
public class MyListener implements ServletContextListener{
    public void contextInitialized(ServletContextEvent ev){
        System.out.println("contextinitialized called...");
        Date today=new Date();
        ServletContext ctxt=ev.getServletContext();
        ctxt.setAttribute("currDate",today);
        System.out.println("Date send...");
    }
     public void contextDestroyed(ServletContextEvent ev){
        System.out.println("contextdestroyed called...");
    }
 

}