package edu.kec.oop;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet(value="/lifecycle",loadOnStartup=1)
public class LifecycleServlet extends HttpServlet {
    @Override public void init() throws ServletException {
        getServletContext().log("LifecycleServlet: init");
    }
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp)
            throws IOException {
        getServletContext().log("LifecycleServlet: doGet");
        resp.setContentType("text/plain;charset=UTF-8");
        resp.getWriter().println("Servlet is alive");
    }
    @Override public void destroy() { getServletContext().log("LifecycleServlet: destroy"); }
}
