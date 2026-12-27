package edu.kec.oop;
import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/session")
public class SessionServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp)
            throws IOException {
        resp.setContentType("text/plain;charset=UTF-8");
        if ("1".equals(req.getParameter("reset"))) {
            HttpSession previous=req.getSession(false);
            if(previous!=null) previous.invalidate();
            resp.getWriter().println("Session reset");
            return;
        }
        HttpSession session=req.getSession(true);
        int count;
        synchronized(session) { // suitable for this single-container teaching example
            Integer old=(Integer)session.getAttribute("count");
            count=old==null?1:old+1;
            session.setAttribute("count",count);
        }
        resp.getWriter().println("Session visits: "+count);
    }
}
