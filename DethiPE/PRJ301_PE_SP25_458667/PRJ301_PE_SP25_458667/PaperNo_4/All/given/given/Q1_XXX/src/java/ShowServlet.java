

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class ShowServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("coachName");
        String position = request.getParameter("position");
        String expStr = request.getParameter("experience");

        try {
            int exp = Integer.parseInt(expStr);
            if (exp <= 0) {
                out.println("Input years of experience is not an integer number > 0 !");
                return;
            }

            out.println("<h2>Coach name: " + name + "</h2>");
            out.println("<h2>Position: " + position + "</h2>");
            out.println("<h2>Experience years: " + exp + "</h2>");

        } catch (NumberFormatException e) {
            out.println("Input years of experience is not an integer number > 0 !");
        }
    }
}
