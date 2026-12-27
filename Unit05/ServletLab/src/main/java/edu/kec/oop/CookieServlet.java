package edu.kec.oop;
import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/cookie")
public class CookieServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp)
            throws IOException {
        boolean returning=false;
        Cookie[] cookies=req.getCookies();
        if(cookies!=null) for(Cookie c:cookies)
            if("visited".equals(c.getName()) && "yes".equals(c.getValue())) returning=true;
        Cookie visit=new Cookie("visited","yes");
        visit.setHttpOnly(true);
        visit.setPath(req.getContextPath()+"/");
        visit.setMaxAge(600);
        resp.addCookie(visit);
        resp.setContentType("text/plain;charset=UTF-8");
        resp.getWriter().println(returning?"Welcome back":"Welcome");
    }
}
