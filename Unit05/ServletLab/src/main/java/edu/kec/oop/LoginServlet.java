package edu.kec.oop;
import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    // Classroom-only credentials. Do not use this mock as production authentication.
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp)
            throws IOException {
        resp.sendRedirect(req.getContextPath()+"/login.html");
    }
    @Override protected void doPost(HttpServletRequest req,HttpServletResponse resp)
            throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/plain;charset=UTF-8");
        if ("student".equals(req.getParameter("username"))
                && "classroom".equals(req.getParameter("password"))) {
            resp.getWriter().println("Login successful (demo only)");
        } else {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            resp.getWriter().println("Invalid credentials");
        }
    }
}
