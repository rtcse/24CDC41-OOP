package edu.kec.oop;
import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/hello")
public class RequestResponseServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp)
            throws IOException {
        String name=req.getParameter("name");
        if (name==null || name.isBlank()) name="Student";
        resp.setContentType("text/plain;charset=UTF-8");
        resp.getWriter().println("Hello, " + name);
        resp.getWriter().println("HTTP method: " + req.getMethod());
    }
}
